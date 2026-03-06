package com.wanted.b_collection.a_list.compare;

import com.wanted.b_collection.a_list.dto.BookDTO;

import java.util.Comparator;


public class Name implements Comparator<BookDTO> {


    @Override
    public int compare(BookDTO o1, BookDTO o2) {
        int result = o1.getTitle().compareTo(o2.getTitle());

        if(result < 0){
            result = -1;
        } else if (result > 0) {
            result = 1;
        } else {
            result = 0;
        }
        return result;
    }
}
