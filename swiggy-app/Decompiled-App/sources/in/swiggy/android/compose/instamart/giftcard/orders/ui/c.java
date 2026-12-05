package in.swiggy.android.compose.instamart.giftcard.orders.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.foundation.lazy.staggeredgrid.t;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33415a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f33417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.f f33418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.f f33419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f33420g;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, kotlin.f fVar, kotlin.f fVar2, Object obj4, int i2) {
        this.f33415a = i2;
        this.b = obj;
        this.f33416c = obj2;
        this.f33417d = obj3;
        this.f33418e = fVar;
        this.f33419f = fVar2;
        this.f33420g = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0042  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iIntValue;
        int i2 = this.f33415a;
        Object obj = this.f33420g;
        kotlin.f fVar = this.f33419f;
        kotlin.f fVar2 = this.f33418e;
        Object obj2 = this.f33417d;
        Object obj3 = this.f33416c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.compose.instamart.giftcard.orders.data.g gVar = (in.swiggy.android.compose.instamart.giftcard.orders.data.g) obj4;
                t tVar = (t) obj3;
                in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar = (in.swiggy.android.compose.instamart.giftcard.orders.data.c) obj2;
                Function1 function1 = (Function1) fVar2;
                Function1 function2 = (Function1) fVar;
                Context context = (Context) obj;
                String str = gVar.b;
                String str2 = gVar.f33392c;
                if (str.equals("SHARE")) {
                    if (tVar != null) {
                        cVar.getClass();
                        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) tVar.b;
                        aVar.d(aVar.s(t.m(cVar), "share-click", tVar.n(cVar), 9999, tVar.d(cVar), tVar.e(cVar)));
                    }
                    function1.invoke(gVar);
                } else if (x.x(str2, "swiggy://support", false) && !StringsKt.T(str2)) {
                    if (tVar != null) {
                        cVar.getClass();
                        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) tVar.b;
                        aVar2.d(aVar2.s(t.m(cVar), "contact-support-click", tVar.n(cVar), 9999, tVar.d(cVar), tVar.e(cVar)));
                    }
                    function2.invoke(str2);
                } else if (!StringsKt.T(str2)) {
                    try {
                        kotlin.k kVar = Result.b;
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str2)));
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        new Result.Failure(th);
                    }
                }
                break;
            default:
                ImageView imageView = (ImageView) obj4;
                in.swiggy.android.dls.imageloading.a aVar3 = (in.swiggy.android.dls.imageloading.a) obj3;
                String str3 = (String) obj2;
                Function0 function0 = (Function0) fVar2;
                Function0 function3 = (Function0) fVar;
                Function0 function4 = (Function0) obj;
                int i3 = CroutonView.f80181i;
                int width = imageView.getWidth();
                Integer numValueOf = Integer.valueOf(width);
                Integer num = null;
                if (width <= 0) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if (layoutParams != null) {
                        int i4 = layoutParams.width;
                        numValueOf = Integer.valueOf(i4);
                        if (i4 <= 0) {
                            numValueOf = null;
                        }
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf == null) {
                    }
                }
                int iIntValue2 = numValueOf.intValue();
                int height = imageView.getHeight();
                Integer numValueOf2 = Integer.valueOf(height);
                if (height <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 == null) {
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i5 = layoutParams2.height;
                        Integer numValueOf3 = Integer.valueOf(i5);
                        if (i5 > 0) {
                            num = numValueOf3;
                        }
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                } else {
                    iIntValue = numValueOf2.intValue();
                }
                aVar3.b.R(aVar3.f45171a.b(iIntValue, iIntValue2, str3), new in.swiggy.android.accounts.fragmentservices.impl.e(function0, imageView, function3, function4));
                break;
        }
        return Unit.f87273a;
    }
}
