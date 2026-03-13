package util;

import model.Account;
import model.BillPayment;
import model.CheckingAccount;
import model.Customer;
import model.FixedDepositAccount;
import model.Loan;
import model.Notification;
import model.SavingsAccount;
import model.StudentAccount;
import model.Transaction;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private final String customerFile = "customers.txt";
    private final String accountFile = "accounts.txt";
    private final String transactionFile = "transactions.txt";
    private final String loanFile = "loans.txt";
    private final String billFile = "billpayments.txt";
    private final String notificationFile = "notifications.txt";

    public void saveCustomer(Customer c) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(customerFile, true))) {
            pw.println(c.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean customerExists(String username) {
        return getCustomer(username) != null;
    }

    public Customer getCustomer(String username) {
        try (BufferedReader br = new BufferedReader(new FileReader(customerFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");

                // New format: userId,username,password,role,email
                if (p.length >= 5 && p[1].equals(username)) {
                    return new Customer(p[0], p[1], p[2], p[4]);
                }

                // Old format: username,password,email
                if (p.length == 3 && p[0].equals(username)) {
                    return new Customer(IdGenerator.generateUserId(), p[0], p[1], p[2]);
                }
            }
        } catch (FileNotFoundException e) {
            return null;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void saveAccount(Account a) {
        List<Account> list = getAllAccounts();
        boolean found = false;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getAccountNumber().equals(a.getAccountNumber())) {
                list.set(i, a);
                found = true;
                break;
            }
        }

        if (!found) {
            list.add(a);
        }

        writeAccounts(list);
    }

    public Account getAccount(String accountNumber) {
        for (Account a : getAllAccounts()) {
            if (a.getAccountNumber().equals(accountNumber)) {
                return a;
            }
        }
        return null;
    }

    public Account getAccountByUsername(String username) {
        for (Account a : getAllAccounts()) {
            if (a.getCustomerUsername().equals(username)) {
                return a;
            }
        }
        return null;
    }

    public List<Account> getAccountsByUsername(String username) {
        List<Account> result = new ArrayList<>();
        for (Account a : getAllAccounts()) {
            if (a.getCustomerUsername().equals(username)) {
                result.add(a);
            }
        }
        return result;
    }

    public List<Account> getAllAccounts() {
        List<Account> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(accountFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");

                if (p.length < 4) {
                    continue;
                }

                String type = p[3];

                if ("SAVINGS".equals(type) && p.length >= 6) {
                    list.add(new SavingsAccount(
                            p[0],
                            p[1],
                            Double.parseDouble(p[2]),
                            Double.parseDouble(p[4]),
                            Double.parseDouble(p[5])
                    ));
                } else if ("CHECKING".equals(type) && p.length >= 5) {
                    list.add(new CheckingAccount(
                            p[0],
                            p[1],
                            Double.parseDouble(p[2]),
                            Double.parseDouble(p[4])
                    ));
                } else if ("STUDENT".equals(type) && p.length >= 5) {
                    list.add(new StudentAccount(
                            p[0],
                            p[1],
                            Double.parseDouble(p[2]),
                            Double.parseDouble(p[4])
                    ));
                } else if ("FIXED".equals(type) && p.length >= 7) {
                    list.add(new FixedDepositAccount(
                            p[0],
                            p[1],
                            Double.parseDouble(p[2]),
                            Double.parseDouble(p[4]),
                            Integer.parseInt(p[5]),
                            Double.parseDouble(p[6])
                    ));
                }
            }
        } catch (FileNotFoundException e) {
            return list;
        } catch (IOException e) {
            e.printStackTrace();
        }

        return list;
    }

    private void writeAccounts(List<Account> list) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(accountFile))) {
            for (Account a : list) {
                pw.println(a.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveTransaction(Transaction t) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(transactionFile, true))) {
            pw.println(t.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Transaction> getTransactionsByAccount(String accountNumber) {
        List<Transaction> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(transactionFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", 6);

                if (p.length < 6) {
                    continue;
                }

                if (p[1].equals(accountNumber)) {
                    Transaction t = new Transaction();
                    t.setTransactionId(p[0]);
                    t.setAccountNumber(p[1]);
                    t.setType(p[2]);
                    t.setAmount(Double.parseDouble(p[3]));

                    try {
                        t.setTimestamp(LocalDateTime.parse(p[4]));
                    } catch (Exception ex) {
                    }

                    t.setDescription(p[5]);
                    list.add(t);
                }
            }
        } catch (FileNotFoundException e) {
            return list;
        } catch (IOException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void saveLoan(Loan loan) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(loanFile, true))) {
            pw.println(loan.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Loan> getLoansByUsername(String username) {
        List<Loan> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(loanFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");

                if (p.length < 6) {
                    continue;
                }

                if (p[1].equals(username)) {
                    list.add(new Loan(
                            p[0],
                            p[1],
                            Double.parseDouble(p[2]),
                            Double.parseDouble(p[3]),
                            Integer.parseInt(p[4]),
                            p[5]
                    ));
                }
            }
        } catch (FileNotFoundException e) {
            return list;
        } catch (IOException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void saveBillPayment(BillPayment billPayment) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(billFile, true))) {
            pw.println(billPayment.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveNotification(Notification notification) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(notificationFile, true))) {
            pw.println(notification.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Notification> getNotificationsByUsername(String username) {
        List<Notification> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(notificationFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", 3);

                if (p.length < 3) {
                    continue;
                }

                if (p[1].equals(username)) {
                    list.add(new Notification(p[0], p[1], p[2]));
                }
            }
        } catch (FileNotFoundException e) {
            return list;
        } catch (IOException e) {
            e.printStackTrace();
        }

        return list;
    }
}