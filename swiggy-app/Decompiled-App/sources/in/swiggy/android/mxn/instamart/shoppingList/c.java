package in.swiggy.android.mxn.instamart.shoppingList;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59950a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f59951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f59952d;

    public c(String str, String str2, ArrayList arrayList, List list) {
        list.getClass();
        this.f59950a = str;
        this.b = arrayList;
        this.f59951c = str2;
        this.f59952d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f59950a.equals(cVar.f59950a) && this.b.equals(cVar.b) && Intrinsics.e(this.f59951c, cVar.f59951c) && Intrinsics.e(this.f59952d, cVar.f59952d);
    }

    public final int hashCode() {
        int iC = androidx.activity.a.c(this.b, this.f59950a.hashCode() * 31, 31);
        String str = this.f59951c;
        return this.f59952d.hashCode() + ((iC + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Initialize(listId=");
        sb.append(this.f59950a);
        sb.append(", items=");
        sb.append(this.b);
        sb.append(", listName=");
        return com.swiggy.gandalf.widgets.v2.h.q(sb, this.f59951c, ", nameSuggestions=", this.f59952d, ")");
    }
}
