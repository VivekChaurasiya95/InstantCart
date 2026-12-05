package in.swiggy.android.docamerapaybill.fragments;

import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.ui.text.w;
import androidx.databinding.ObservableArrayList;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.dochatbot.ui.ChatBotScreenFragment;
import in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$LogoState;
import in.swiggy.android.dochatbot.viewmodels.x;
import in.swiggy.android.dogallery.ui.DineoutMenuFragment;
import in.swiggy.android.nux.databinding.n;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45389a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i2) {
        this.f45389a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        boolean z2;
        ObservableArrayList observableArrayList;
        int i2 = this.f45389a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = PayBillDineoutFragment.C0;
                ((LinearLayout) obj).setActivated(z);
                return;
            case 1:
                ChatBotScreenFragment chatBotScreenFragment = (ChatBotScreenFragment) obj;
                int i4 = ChatBotScreenFragment.g1;
                ((x) chatBotScreenFragment.u1()).H.f(z);
                if (z) {
                    x xVar = (x) chatBotScreenFragment.u1();
                    xVar.X.setValue(new l(new in.swiggy.android.dochatbot.events.d(false)));
                    if (!xVar.A0) {
                        xVar.c0.setValue(new l(ChatBotScreenFragmentViewModel$LogoState.FINAL_WITH_ANIM));
                    }
                    in.swiggy.android.dochatbot.events.f fVarT3 = xVar.T3();
                    String strValueOf = String.valueOf(xVar.e1.getValue());
                    String str = xVar.f45689k;
                    String str2 = xVar.t;
                    if (str2 == null) {
                        str2 = "";
                    }
                    int i5 = fVarT3.f45521a;
                    str.getClass();
                    switch (i5) {
                        case 0:
                            String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str2), new Pair("conversation_id", strValueOf))));
                            string.getClass();
                            fVarT3.b.d(fVarT3.b.s(str, "message-bar", "message-bar-click", 9999, string, p0.c()));
                            return;
                        default:
                            String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str2), new Pair("conversation_id", strValueOf))));
                            string2.getClass();
                            fVarT3.b.d(fVarT3.b.s(str, "message-bar", "message-bar-click", 9999, string2, p0.c()));
                            return;
                    }
                }
                return;
            case 2:
                DineoutMenuFragment dineoutMenuFragment = (DineoutMenuFragment) obj;
                if (!z) {
                    int i6 = DineoutMenuFragment.A1;
                    return;
                }
                if (dineoutMenuFragment.y1) {
                    dineoutMenuFragment.y1 = false;
                    return;
                }
                in.swiggy.android.analytics.interfaces.a aVar = ((in.swiggy.android.dogallery.viewmodel.d) dineoutMenuFragment.u1()).p;
                if (aVar == null) {
                    Intrinsics.l("mSwiggyEventHandler");
                    throw null;
                }
                if (aVar != null) {
                    aVar.d(aVar.s("dineout_search_menu", "search_bar", "-", 9999, "-", null));
                    return;
                } else {
                    Intrinsics.l("mSwiggyEventHandler");
                    throw null;
                }
            case 3:
                in.swiggy.android.feature.filters.viewmodel.h hVar = (in.swiggy.android.feature.filters.viewmodel.h) obj;
                if (z) {
                    hVar.Z1.f(hVar.f4().getString(m.filter_search_a11y_instruction));
                    return;
                }
                return;
            case 4:
                in.swiggy.android.feature.offers.newsortfilter.viewmodel.c cVar = (in.swiggy.android.feature.offers.newsortfilter.viewmodel.c) obj;
                if (z) {
                    cVar.s4("click-facet-half-card-search");
                    return;
                }
                return;
            case 5:
                ((w) obj).invoke(Boolean.valueOf(z));
                return;
            default:
                n nVar = (n) ((org.jose4j.jwa.e) obj).b;
                in.swiggy.android.nux.login.f fVar = nVar.M;
                if (fVar != null && (observableArrayList = fVar.p1) != null) {
                    z2 = observableArrayList.isEmpty() ^ true;
                }
                nVar.B.setVisibility((z && z2) ? 0 : 8);
                nVar.C.setRotation(z ? 180.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return;
        }
    }
}
