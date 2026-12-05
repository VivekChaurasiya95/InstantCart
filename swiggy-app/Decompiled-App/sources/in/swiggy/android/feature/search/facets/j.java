package in.swiggy.android.feature.search.facets;

import android.view.View;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50305a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i2) {
        this.f50305a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50305a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                k kVar = (k) obj;
                in.swiggy.android.commons.utils.contextservice.c cVar = kVar.f50311g;
                if (cVar != null) {
                    return in.swiggy.android.commons.utils.contextservice.c.f(cVar, kVar.e().n(in.swiggy.android.commonsui.ui.g.dimen_24dp), kVar.e().n(in.swiggy.android.commonsui.ui.g.dimen_69dp), kVar.f50306a.i(), null, kVar.f50314j, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                }
                Intrinsics.l("contextService");
                throw null;
            case 1:
                k kVar2 = (k) obj;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = kVar2.f50311g;
                if (cVar2 != null) {
                    return in.swiggy.android.commons.utils.contextservice.c.f(cVar2, kVar2.e().n(in.swiggy.android.commonsui.ui.g.dimen_24dp), kVar2.e().n(in.swiggy.android.commonsui.ui.g.dimen_69dp), kVar2.f50306a.p(), null, kVar2.f50314j, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                }
                Intrinsics.l("contextService");
                throw null;
            default:
                return (View) obj;
        }
    }
}
