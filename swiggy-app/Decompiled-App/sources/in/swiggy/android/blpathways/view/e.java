package in.swiggy.android.blpathways.view;

import android.content.res.ColorStateList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30686a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f30686a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f30686a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((h) obj2).f30690a.setImageTintList((ColorStateList) obj);
                break;
            default:
                ((in.swiggy.android.blpathways.databinding.g) obj2).f30562c.setImageTintList((ColorStateList) obj);
                break;
        }
        return Unit.f87273a;
    }
}
