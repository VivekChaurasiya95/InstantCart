package in.swiggy.android.view.filtergroup;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public class k extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.filterchip.inline.p f68238a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f68239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f68240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f68241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f68242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f68243g;

    public k(in.swiggy.android.dls.filterchip.inline.p pVar, boolean z, Function0 function0, ObservableField observableField, String str, ObservableInt observableInt, String str2) {
        pVar.getClass();
        str2.getClass();
        this.f68238a = pVar;
        this.b = z;
        this.f68239c = function0;
        this.f68240d = observableField;
        this.f68241e = str;
        this.f68242f = observableInt;
        this.f68243g = str2;
    }

    @Override // in.swiggy.android.view.filtergroup.r
    public String b() {
        return this.f68243g;
    }

    public final String d() {
        in.swiggy.android.nux.loginlimit.h hVar = this.f68238a.f45135a;
        if (hVar instanceof in.swiggy.android.dls.filterchip.inline.a) {
            return ((in.swiggy.android.dls.filterchip.inline.a) hVar).b;
        }
        if (!(hVar instanceof in.swiggy.android.dls.filterchip.inline.b)) {
            return hVar instanceof in.swiggy.android.dls.filterchip.inline.c ? ((in.swiggy.android.dls.filterchip.inline.c) hVar).b : "Inline";
        }
        String str = ((in.swiggy.android.dls.filterchip.inline.b) hVar).b;
        return str == null ? "InlineWithLogo" : str;
    }
}
