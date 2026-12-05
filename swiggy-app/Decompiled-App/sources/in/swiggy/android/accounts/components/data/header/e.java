package in.swiggy.android.accounts.components.data.header;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29312a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f29314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f29315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f29316f;

    public e(String str, String str2, String str3, Function0 function0, Function0 function1, boolean z, in.swiggy.android.widget.instamart.item.kit.marker.c cVar) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        function0.getClass();
        function1.getClass();
        this.f29312a = str;
        this.b = str2;
        this.f29313c = str3;
        this.f29314d = function0;
        this.f29315e = function1;
        this.f29316f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f29312a, eVar.f29312a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f29313c, eVar.f29313c) && Intrinsics.e(this.f29314d, eVar.f29314d) && Intrinsics.e(this.f29315e, eVar.f29315e) && this.f29316f == eVar.f29316f && Intrinsics.e(null, null);
    }

    public final int hashCode() {
        return defpackage.w.c(androidx.activity.a.e(this.f29315e, androidx.activity.a.e(this.f29314d, defpackage.w.b(defpackage.w.b(this.f29312a.hashCode() * 31, 31, this.b), 31, this.f29313c), 31), 31), 31, this.f29316f) + 0;
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("InAppUpdateRowUIState(title=", this.f29312a, ", subtitle=", this.b, ", versionName=");
        sbW.append(this.f29313c);
        sbW.append(", clickAction=");
        sbW.append(this.f29314d);
        sbW.append(", onLogImpressionAction=");
        sbW.append(this.f29315e);
        sbW.append(", showTopSeparator=");
        sbW.append(this.f29316f);
        sbW.append(", actionButton=");
        sbW.append((Object) null);
        sbW.append(")");
        return sbW.toString();
    }
}
