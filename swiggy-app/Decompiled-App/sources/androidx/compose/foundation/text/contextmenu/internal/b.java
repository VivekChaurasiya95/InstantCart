package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.ui.layout.c0;
import com.payu.threedsbase.constants.APIConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4601a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.text.contextmenu.provider.e f4602c;

    public /* synthetic */ b(h hVar, androidx.compose.foundation.text.contextmenu.provider.e eVar, int i2) {
        this.f4601a = i2;
        this.b = hVar;
        this.f4602c = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f4601a;
        int i3 = 0;
        androidx.compose.foundation.text.contextmenu.provider.e eVar = this.f4602c;
        h hVar = this.b;
        switch (i2) {
            case 0:
                a aVar = hVar.f4616f;
                androidx.activity.e eVar2 = new androidx.activity.e(eVar, 11);
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                hVar.f4615e.d(new d(i3, ref$ObjectRef, eVar2), "dataBuilder", aVar);
                Object obj = ref$ObjectRef.f87429a;
                if (obj != null) {
                    return (androidx.compose.foundation.text.contextmenu.data.c) obj;
                }
                Intrinsics.l(APIConstants.PAYMENT_API_RESULT);
                throw null;
            case 1:
                a aVar2 = hVar.f4617g;
                b bVar = new b(hVar, eVar, 2);
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                hVar.f4615e.d(new d(i3, ref$ObjectRef2, bVar), "positioner", aVar2);
                Object obj2 = ref$ObjectRef2.f87429a;
                if (obj2 != null) {
                    return (androidx.compose.ui.geometry.c) obj2;
                }
                Intrinsics.l(APIConstants.PAYMENT_API_RESULT);
                throw null;
            default:
                Object objInvoke = hVar.f4613c.invoke();
                c0 c0Var = (c0) (((c0) objInvoke).f() ? objInvoke : null);
                return c0Var == null ? androidx.compose.ui.geometry.c.f6992e : eVar.D0(c0Var).i(c0Var.e0(0L));
        }
    }
}
