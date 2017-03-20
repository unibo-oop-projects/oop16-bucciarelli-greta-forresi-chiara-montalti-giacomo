package it.unibo.coinquify.tests;
import static org.junit.Assert.assertEquals;

import java.io.IOException;
import java.util.Iterator;

import org.junit.Test;

import it.unibo.coinquify.noticeboard.model.NoticeBoard;
import it.unibo.coinquify.noticeboard.model.NoticeBoardImpl;
import it.unibo.coinquify.noticeboard.model.PostIt;

//CHECKSTYLE:OFF
public class TestNoticeBoard {

    @Test
    public void testPostIt() throws ClassNotFoundException, IOException{
        final NoticeBoard bacheca = new NoticeBoardImpl();

        //Delete all existing postit loaded by default 
        final Iterator<PostIt> iterator = bacheca.getPostIt().iterator();
        while(iterator.hasNext()){
            final PostIt pst =iterator.next();
            bacheca.deletePostIt(pst);
        }
        assertEquals(bacheca.getPostIt().size(), 0);
    }
    
    @Test
    public void testRules(){
        
    }
}
