package in.swiggy.android.dosplitbill.presentation.mvi;

import in.swiggy.android.dosplitbill.data.model.Contact;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Contact f47288a;

    public e(Contact contact) {
        this.f47288a = contact;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f47288a.equals(((e) obj).f47288a);
    }

    public final int hashCode() {
        return this.f47288a.hashCode();
    }

    public final String toString() {
        return "ToggleContact(contact=" + this.f47288a + ")";
    }
}
