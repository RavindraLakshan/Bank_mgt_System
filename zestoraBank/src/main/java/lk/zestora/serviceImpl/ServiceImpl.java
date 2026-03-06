package lk.zestora.serviceImpl;

import lk.zestora.accountDto.AccountDto;
import lk.zestora.services.Services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ServiceImpl implements Services {

    @Override
    public boolean createAccount(AccountDto accountDto) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/zestoraBank", "root", "Ravi80077@");
            PreparedStatement preparedStatement = connection.prepareStatement("insert into accounts (account_No,name,account_type,balance) values(?,?,?,?)");
            preparedStatement.setObject(1,accountDto.getAccountNo());
            preparedStatement.setObject(2,accountDto.getHolderName());
            preparedStatement.setObject(3,accountDto.getAccountType());
            preparedStatement.setObject(4,accountDto.getBalance());


            int i = preparedStatement.executeUpdate();
            if (i > 0) {
                return true;
            }else {
                return false;
            }


        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean deposit(AccountDto accountDto2) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/zestoraBank", "root", "Ravi80077@");
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE accounts set balance = balance + ?  where account_No = ? and account_Type = ?");
            preparedStatement.setFloat(1,accountDto2.getBalance());
            preparedStatement.setInt(2,accountDto2.getAccountNo());
            preparedStatement.setString(3,accountDto2.getAccountType());

            int i = preparedStatement.executeUpdate();
            if (i > 0) {
                return true;
            }else {
                return false;
            }


        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public boolean withdraw(AccountDto accountDto3) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/zestoraBank", "root", "Ravi80077@");
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE accounts set balance = balance - ?  where account_No = ? and account_Type = ?");
            preparedStatement.setFloat(1,accountDto3.getBalance());
            preparedStatement.setInt(2,accountDto3.getAccountNo());
            preparedStatement.setString(3,accountDto3.getAccountType());

            int i = preparedStatement.executeUpdate();
            if (i > 0) {
                return true;
            }else {
                return false;
            }


        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean transferMoney(int accountNo, int receiverAccountNo, float amount) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/zestoraBank", "root", "Ravi80077@");
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE accounts set balance = balance - ?  where account_No = ? ");
            connection.setAutoCommit(false);

            preparedStatement.setFloat(1,amount);
            preparedStatement.setInt(2,accountNo);

            int from = preparedStatement.executeUpdate();

            if (from > 0) {

                PreparedStatement preparedStatement2 = connection.prepareStatement("UPDATE accounts set balance = balance + ?  where account_No = ? ");
                preparedStatement2.setFloat(1,amount);
                preparedStatement2.setInt(2,receiverAccountNo);

                int to = preparedStatement2.executeUpdate();

                if (to > 0) {
                    connection.commit();
                    return true;
                }else{
                    connection.rollback();
                    connection.setAutoCommit(true);
                    return false;
                }


            }else {
                connection.rollback();
                connection.setAutoCommit(true);
                return false;
            }


        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
