package in.swiggy.android.dosplitbill.data.repository;

import android.app.Application;
import android.database.Cursor;
import in.swiggy.android.commons.utils.e;
import in.swiggy.android.dosplitbill.presentation.viewmodel.ContactViewModel$loadContacts$$inlined$ioScope$1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f47283a;

    public a(Application application) {
        e eVar = e.f31961a;
        application.getClass();
        this.f47283a = application;
    }

    public static final String a(a aVar, Cursor cursor, int i2) {
        if (i2 < 0 || cursor.isNull(i2)) {
            return null;
        }
        return cursor.getString(i2);
    }

    public final Object b(ContactViewModel$loadContacts$$inlined$ioScope$1 contactViewModel$loadContacts$$inlined$ioScope$1) {
        return n.D(e.f31962c, new ContactRepository$getContacts$2(this, null), contactViewModel$loadContacts$$inlined$ioScope$1);
    }
}
