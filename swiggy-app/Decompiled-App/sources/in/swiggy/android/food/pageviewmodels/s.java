package in.swiggy.android.food.pageviewmodels;

import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.pageviewmodels.j0;
import in.swiggy.android.mndutils.navigation.h0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50955a;
    public final /* synthetic */ y b;

    public /* synthetic */ s(y yVar, int i2) {
        this.f50955a = i2;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50955a;
        boolean z = false;
        y yVar = this.b;
        switch (i2) {
            case 0:
                ApiSource apiSource = ApiSource.Others;
                RequestMode.REQUEST_MODE_INVALID request_mode_invalid = RequestMode.REQUEST_MODE_INVALID.INSTANCE;
                in.swiggy.koordinates.core.e eVar = yVar.X3;
                if (eVar != null) {
                    yVar.Z5(eVar, apiSource, null, request_mode_invalid);
                }
                return Unit.f87273a;
            case 1:
                String strG = ((in.swiggy.android.repositories.saveablecontexts.f) yVar.R4()).G();
                strG.getClass();
                return strG;
            case 2:
                yVar.S.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.u.f57388a));
                return Unit.f87273a;
            case 3:
                return Boolean.valueOf(yVar.q4().e().w.b);
            case 4:
                return Boolean.valueOf(yVar.n5().q.b);
            case 5:
                LinkedHashSet linkedHashSet = yVar.n5().o;
                if (linkedHashSet == null || !linkedHashSet.isEmpty()) {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        if (((j0) it.next()).f42241c instanceof in.swiggy.android.widget.primaryfilters.b) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 6:
                Integer num = yVar.u;
                return Integer.valueOf(num != null ? num.intValue() : ((Number) yVar.W4.getValue()).intValue());
            case 7:
                return Integer.valueOf(yVar.v6());
            case 8:
                return Boolean.valueOf(yVar.V4.b);
            default:
                com.facebook.appevents.codeless.i.f15996a = true;
                if (yVar.A4) {
                    yVar.i6(false);
                }
                yVar.S.setValue(new in.swiggy.android.commons.utils.l(h0.f57288a));
                return Unit.f87273a;
        }
    }
}
