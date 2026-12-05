package in.swiggy.android.instamartcommons.fragments;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55062a;
    public final /* synthetic */ ItemPassInvalidHalfCardFragment b;

    public /* synthetic */ a(ItemPassInvalidHalfCardFragment itemPassInvalidHalfCardFragment, int i2) {
        this.f55062a = i2;
        this.b = itemPassInvalidHalfCardFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        int i2 = this.f55062a;
        ItemPassInvalidHalfCardFragment itemPassInvalidHalfCardFragment = this.b;
        switch (i2) {
            case 0:
                return ItemPassInvalidHalfCardFragment.u1(itemPassInvalidHalfCardFragment);
            case 1:
                itemPassInvalidHalfCardFragment.dismissAllowingStateLoss();
                return Unit.f87273a;
            default:
                in.swiggy.android.analytics.interfaces.a aVar = itemPassInvalidHalfCardFragment.O;
                if (aVar == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                if (aVar == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                String str = itemPassInvalidHalfCardFragment.Q;
                if (str == null) {
                    str = "-";
                }
                String str2 = str;
                JSONObject jSONObject = new JSONObject();
                String str3 = itemPassInvalidHalfCardFragment.R;
                if (str3 != null) {
                    jSONObject.put("itemId", str3);
                }
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                aVar.d(aVar.i(str2, "click-price-reduced-halfcard", "-", null, string, o0.b(new Pair("bl", "IM"))));
                Function0 function0 = itemPassInvalidHalfCardFragment.S;
                if (function0 != null) {
                    function0.invoke();
                }
                itemPassInvalidHalfCardFragment.dismissAllowingStateLoss();
                return Unit.f87273a;
        }
    }
}
