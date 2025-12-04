package cn.zeke.middleware.ormframework.test.dao;

import cn.zeke.middleware.ormframework.test.po.User;

public interface IUserDao {

     User queryUserInfoById(Long id);

}
