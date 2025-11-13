package core;

import visitors.IEmployeeVisitor;

public interface IEmployee {
    int accept(IEmployeeVisitor visitor);
}
