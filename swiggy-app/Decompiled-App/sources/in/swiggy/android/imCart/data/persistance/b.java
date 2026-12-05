package in.swiggy.android.imCart.data.persistance;

import android.content.Context;
import android.content.SharedPreferences;
import in.swiggy.android.analytics.newrelic.h;
import in.swiggy.android.imCart.data.i;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.NudgeComms;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f52325a;
    public final r b;

    public b(Context context, boolean z) {
        context.getClass();
        this.f52325a = z ? context.getSharedPreferences("gifting_cart_pref", 0) : context.getSharedPreferences("im_native_cart_pref", 0);
        this.b = s.a(new h(21));
    }

    public final Unit a() {
        SharedPreferences sharedPreferences = this.f52325a;
        sharedPreferences.edit().remove("im_cart_data").apply();
        sharedPreferences.edit().remove("im_offer_data").apply();
        Unit unit = Unit.f87273a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return unit;
    }

    public final i b() {
        String string = this.f52325a.getString("im_cart_data", null);
        if (string != null) {
            try {
                r rVar = this.b;
                rVar.getClass();
                return (i) rVar.b(string, i.Companion.serializer());
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final NudgeComms c() {
        String string = this.f52325a.getString("im_offer_data", null);
        if (string != null) {
            try {
                r rVar = this.b;
                rVar.getClass();
                return (NudgeComms) rVar.b(string, NudgeComms.INSTANCE.serializer());
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final Unit d(i iVar) {
        r rVar = this.b;
        rVar.getClass();
        String strD = rVar.d(i.Companion.serializer(), iVar);
        SharedPreferences.Editor editorEdit = this.f52325a.edit();
        editorEdit.putString("im_cart_data", strD);
        editorEdit.apply();
        return Unit.f87273a;
    }
}
