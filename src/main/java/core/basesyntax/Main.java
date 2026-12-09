package core.basesyntax;

import core.basesyntax.dao.CommentDao;
import core.basesyntax.dao.MessageDao;
import core.basesyntax.dao.SmileDao;
import core.basesyntax.dao.UserDao;
import core.basesyntax.dao.impl.CommentDaoImpl;
import core.basesyntax.dao.impl.MessageDaoImpl;
import core.basesyntax.dao.impl.SmileDaoImpl;
import core.basesyntax.dao.impl.UserDaoImpl;
import core.basesyntax.model.Comment;
import core.basesyntax.model.Message;
import core.basesyntax.model.MessageDetails;
import core.basesyntax.model.Smile;
import core.basesyntax.model.User;
import core.basesyntax.util.HibernateUtil;
import java.util.List;
import org.hibernate.SessionFactory;

public class Main {
    public static void main(String[] args) {

        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

        SmileDao smileDao = new SmileDaoImpl(sessionFactory);
        Smile smile = new Smile();
        smile.setValue("like");
        smileDao.create(smile);

        UserDao userDao = new UserDaoImpl(sessionFactory);
        User bob = new User();
        bob.setUsername("Bob");
        userDao.create(bob);

        MessageDetails details = new MessageDetails();
        details.setSender("bob@com.ua");

        MessageDao messageDao = new MessageDaoImpl(sessionFactory);
        Message message = new Message();
        message.setMessageDetails(details);
        messageDao.create(message);

        CommentDao commentDao = new CommentDaoImpl(sessionFactory);
        Comment comment = new Comment();
        comment.setSmiles(List.of(smile));
        commentDao.create(comment);

        System.out.println(commentDao.getAll());
    }
}
