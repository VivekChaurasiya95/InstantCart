package in.swiggy.android.imCart.data.persistance;

import android.content.SharedPreferences;
import in.swiggy.android.imCart.data.i;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.NudgeComms;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f52324a;

    public a(b bVar) {
        bVar.getClass();
        this.f52324a = bVar;
    }

    public final Unit a(i iVar) {
        Unit unitD = this.f52324a.d(iVar);
        return unitD == CoroutineSingletons.COROUTINE_SUSPENDED ? unitD : Unit.f87273a;
    }

    public final Unit b(NudgeComms nudgeComms) {
        b bVar = this.f52324a;
        r rVar = bVar.b;
        rVar.getClass();
        String strD = rVar.d(NudgeComms.INSTANCE.serializer(), nudgeComms);
        SharedPreferences.Editor editorEdit = bVar.f52325a.edit();
        editorEdit.putString("im_offer_data", strD);
        editorEdit.apply();
        Unit unit = Unit.f87273a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return unit;
    }
}
