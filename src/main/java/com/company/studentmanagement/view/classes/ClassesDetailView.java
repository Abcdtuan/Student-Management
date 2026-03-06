package com.company.studentmanagement.view.classes;

import com.company.studentmanagement.entity.Classes;
import com.company.studentmanagement.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "classeses/:id", layout = MainView.class)
@ViewController(id = "Classes.detail")
@ViewDescriptor(path = "classes-detail-view.xml")
@EditedEntityContainer("classesDc")
public class ClassesDetailView extends StandardDetailView<Classes> {
}