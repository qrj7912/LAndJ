package com.LAndJ.pojo;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Data
@Component
public class Picture implements Serializable {
    private static final long serialVersionUID = 18L;

    // 图片id
    private String pid;
    // 图片名字
    private String pname;
    // 图片格式
    private String ptype;
    // 图片存放位置
    private String pposition;

    @Override
    public String toString() {
        return "Picture{" +
                "pid='" + pid + '\'' +
                ", pname='" + pname + '\'' +
                ", ptype='" + ptype + '\'' +
                ", pposition='" + pposition + '\'' +
                '}';
    }
}
