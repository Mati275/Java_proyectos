package respositories;

import domain.model.PlayerUser;

import java.util.List;

public interface UserRepository {

    public void saveUser( PlayerUser playerUser );

    public PlayerUser findUser( String username, String password );

    public List<PlayerUser> getRanking();



}
