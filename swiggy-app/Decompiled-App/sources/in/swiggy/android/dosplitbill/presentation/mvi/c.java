package in.swiggy.android.dosplitbill.presentation.mvi;

import in.swiggy.android.dosplitbill.data.model.Contact;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Contact f47286a;

    public c(Contact contact) {
        contact.getClass();
        this.f47286a = contact;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f47286a, ((c) obj).f47286a);
    }

    public final int hashCode() {
        return this.f47286a.hashCode();
    }

    public final String toString() {
        return "RemoveContact(contact=" + this.f47286a + ")";
    }
}
