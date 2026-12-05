package in.swiggy.android.accounts.components.data.footer;

import androidx.appcompat.widget.a1;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29281a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f29283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f29284e;

    public c(Integer num, String str, String str2, String str3, Function0 function0) {
        str.getClass();
        str3.getClass();
        function0.getClass();
        this.f29281a = str;
        this.b = str2;
        this.f29282c = str3;
        this.f29283d = function0;
        this.f29284e = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f29281a, cVar.f29281a) && this.b.equals(cVar.b) && Intrinsics.e(this.f29282c, cVar.f29282c) && Intrinsics.e(this.f29283d, cVar.f29283d) && this.f29284e.equals(cVar.f29284e);
    }

    public final int hashCode() {
        return h.d(this.f29284e, androidx.activity.a.e(this.f29283d, w.b(w.b(this.f29281a.hashCode() * 31, 31, this.b), 31, this.f29282c), 31), 961);
    }

    public final String toString() {
        StringBuilder sbW = w.w("FooterInfoUiState(title=", this.f29281a, ", description=", this.b, ", buttonText=");
        sbW.append(this.f29282c);
        sbW.append(", buttonClickAction=");
        sbW.append(this.f29283d);
        sbW.append(", leadingIcon=");
        return a1.l(sbW, this.f29284e, ", buttonIcon=null, cardImage=null)");
    }
}
