package in.swiggy.android.feature.vegmode;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.VegModeUserPrefOption;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50595a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f50596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final VegModeUserPrefOption f50597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f50598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f50599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f50600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f50601h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f50602i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f50603j;

    public l(String str, String str2, List list, VegModeUserPrefOption vegModeUserPrefOption, String str3, String str4, Function0 function0, Function0 function1, Function1 function2, Function0 function3) {
        str.getClass();
        vegModeUserPrefOption.getClass();
        this.f50595a = str;
        this.b = str2;
        this.f50596c = list;
        this.f50597d = vegModeUserPrefOption;
        this.f50598e = str3;
        this.f50599f = str4;
        this.f50600g = function0;
        this.f50601h = function1;
        this.f50602i = function2;
        this.f50603j = function3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f50595a, lVar.f50595a) && this.b.equals(lVar.b) && this.f50596c.equals(lVar.f50596c) && Intrinsics.e(this.f50597d, lVar.f50597d) && this.f50598e.equals(lVar.f50598e) && this.f50599f.equals(lVar.f50599f) && this.f50600g.equals(lVar.f50600g) && this.f50601h.equals(lVar.f50601h) && this.f50602i.equals(lVar.f50602i) && this.f50603j.equals(lVar.f50603j);
    }

    public final int hashCode() {
        return this.f50603j.hashCode() + androidx.activity.a.b(androidx.activity.a.e(this.f50601h, androidx.activity.a.e(this.f50600g, defpackage.w.b(defpackage.w.b((this.f50597d.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b(this.f50595a.hashCode() * 31, 31, this.b), 31, this.f50596c)) * 31, 31, this.f50598e), 31, this.f50599f), 31), 31), 31, this.f50602i);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("Enable(title=", this.f50595a, ", image=", this.b, ", options=");
        sbW.append(this.f50596c);
        sbW.append(", vegModeUserPrefOption=");
        sbW.append(this.f50597d);
        sbW.append(", ctaText=");
        androidx.compose.ui.unit.a.z(sbW, this.f50598e, ", ctaSubtext=", this.f50599f, ", onCtaClick=");
        x0.C(sbW, this.f50600g, ", onDismiss=", this.f50601h, ", optionSelected=");
        sbW.append(this.f50602i);
        sbW.append(", onVegModePreferenceChanged=");
        sbW.append(this.f50603j);
        sbW.append(")");
        return sbW.toString();
    }
}
