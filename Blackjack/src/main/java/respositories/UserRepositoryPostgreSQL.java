package respositories;


import db.MakeConnection;
import domain.model.PlayerUser;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class UserRepositoryPostgreSQL implements UserRepository {


    @Override
    public void saveUser(PlayerUser playerUser) {

        String sql = "INSERT INTO users VALUES (?,?,?,?,?,?,?)";    // Los "?" son placeholders, que son tipos de variables que deben de ser substituidos posteriormente
                                                                    // Se tiene que ir a file -> settings -> SQL dialect ; Para que haya autocompletado

        try(
                Connection connection = MakeConnection.getConnection();
                PreparedStatement statement =  connection.prepareStatement(sql)

                ){

            statement.setInt(1, playerUser.getUser_id());

            statement.setString(2, playerUser.get);

            statement.setString(3, playerUser.getUser_id());

            statement.setString(4, playerUser.getUser_id());

            statement.setString(5, playerUser.getUser_id());

            statement.setString(6, playerUser.getUser_id());

            statement.setString(7, playerUser.getUser_id());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public PlayerUser findUser(String username, String password) {
        return null;
    }

    @Override
    public List<PlayerUser> getRanking() {
        return List.of();
    }
}
