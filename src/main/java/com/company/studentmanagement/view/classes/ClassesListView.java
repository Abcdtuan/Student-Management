package com.company.studentmanagement.view.classes;

import com.company.studentmanagement.entity.Classes;
import com.company.studentmanagement.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "classeses", layout = MainView.class)
@ViewController(id = "Classes.list")
@ViewDescriptor(path = "classes-list-view.xml")
@LookupComponent("classesesDataGrid")
@DialogMode(width = "64em")
public class ClassesListView extends StandardListView<Classes> {
}