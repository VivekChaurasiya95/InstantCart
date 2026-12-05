package androidx.core.app;

import android.app.Notification;
import android.app.Person;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t0 {
    public static void a(Notification.Builder builder, Person person) {
        builder.addPerson(person);
    }

    public static e1 b(Person person) {
        CharSequence name = person.getName();
        IconCompat iconCompatB = person.getIcon() != null ? IconCompat.b(person.getIcon()) : null;
        String uri = person.getUri();
        String key = person.getKey();
        boolean zIsBot = person.isBot();
        boolean zIsImportant = person.isImportant();
        e1 e1Var = new e1();
        e1Var.f9609a = name;
        e1Var.b = iconCompatB;
        e1Var.f9610c = uri;
        e1Var.f9611d = key;
        e1Var.f9612e = zIsBot;
        e1Var.f9613f = zIsImportant;
        return e1Var;
    }

    public static void c(Notification.Action.Builder builder) {
        builder.setSemanticAction(0);
    }

    public static Person d(e1 e1Var) {
        Person.Builder name = new Person.Builder().setName(e1Var.f9609a);
        IconCompat iconCompat = e1Var.b;
        return name.setIcon(iconCompat != null ? iconCompat.i(null) : null).setUri(e1Var.f9610c).setKey(e1Var.f9611d).setBot(e1Var.f9612e).setImportant(e1Var.f9613f).build();
    }
}
