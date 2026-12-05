package in.swiggy.android.dash.alternativeselection;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonsui.ui.fragment.DataBindingFragment;
import in.swiggy.android.commonsui.ui.fragment.j;
import in.swiggy.android.dash.i;
import in.swiggy.android.dash.l;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/dash/alternativeselection/AlternativeSelectionFragment;", "Lin/swiggy/android/commonsui/ui/fragment/DataBindingFragment;", "Lin/swiggy/android/dash/databinding/f;", "Lin/swiggy/android/dash/alternativeselection/f;", "Lin/swiggy/android/commonsui/ui/fragment/j;", "<init>", "()V", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AlternativeSelectionFragment extends DataBindingFragment<in.swiggy.android.dash.databinding.f, f> implements j {
    public int P;
    public boolean Q;
    public f R;

    @Override // in.swiggy.android.commonsui.ui.fragment.j
    public final boolean onBackPress() {
        f fVar = this.R;
        if (fVar == null) {
            Intrinsics.l("alternativeSelectionFragmentViewModel");
            throw null;
        }
        if (!fVar.f40751j) {
            return false;
        }
        fVar.f40752k.invoke();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.Q = in.swiggy.android.widget.grid.rxcards.view.di.b.i0(getActivity(), true);
        this.P = in.swiggy.android.widget.grid.rxcards.view.di.b.A(0, getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        in.swiggy.android.widget.grid.rxcards.view.di.b.i0(getActivity(), this.Q);
        in.swiggy.android.widget.grid.rxcards.view.di.b.A(this.P, getActivity());
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0103  */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        List alternatives;
        List alternatives2;
        List<DashItem> alternatives3;
        Image image;
        Resources resources;
        DisplayMetrics displayMetrics;
        view.getClass();
        f fVar = this.R;
        if (fVar == null) {
            Intrinsics.l("alternativeSelectionFragmentViewModel");
            throw null;
        }
        com.google.android.exoplayer2.text.pgs.c cVar = fVar.f40748g;
        ObservableArrayList observableArrayList = fVar.f40753l;
        DashItem dashItem = fVar.b;
        ObservableInt observableInt = fVar.f40754m;
        Context context = ((AlternativeSelectionFragment) cVar.b).getF30397e();
        observableInt.f((int) (((double) ((context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 0 : displayMetrics.widthPixels)) * 0.08d));
        fVar.n.f(cVar.t());
        fVar.o.f(cVar.t());
        fVar.p.f(dashItem != null ? dashItem.getName() : null);
        observableArrayList.clear();
        if (dashItem != null && (alternatives3 = dashItem.getAlternatives()) != null) {
            for (DashItem dashItem2 : alternatives3) {
                in.swiggy.android.commons.utils.contextservice.c cVar2 = fVar.f40746e;
                k kVar = fVar.f40747f;
                in.swiggy.android.dash.alternativeselection.list.a aVar = new in.swiggy.android.dash.alternativeselection.list.a(dashItem2, cVar2, kVar, cVar, new in.swiggy.android.dagger.generated.c(1));
                observableArrayList.add(aVar);
                HashMap mapE = p0.e(new Pair("id", dashItem2.getItemId()));
                int iR = cVar.r();
                ObservableInt observableInt2 = aVar.f40756c;
                observableInt2.f(iR);
                int iS = cVar.s();
                ObservableInt observableInt3 = aVar.f40757d;
                observableInt3.f(iS);
                observableInt2.b();
                observableInt3.b();
                String string = kVar.getString(l.price);
                Double price = dashItem2.getPrice();
                aVar.f40758e.f(string + ComposeSessionReplayConstants.Formats.COLON_SPACE + s.q(price != null ? price.doubleValue() : 0.0d));
                Double price2 = dashItem2.getPrice();
                ObservableInt observableInt4 = aVar.f40759f;
                if (price2 == null) {
                    observableInt4.f(8);
                } else {
                    Double price3 = dashItem2.getPrice();
                    if ((price3 != null ? price3.doubleValue() : 0.0d) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        observableInt4.f(8);
                    } else {
                        observableInt4.f(0);
                    }
                }
                List image2 = dashItem2.getImage();
                String id = (image2 == null || (image = (Image) image2.get(0)) == null) ? null : image.getId();
                String strF = id == null ? "" : id;
                Boolean boolValueOf = id != null ? Boolean.valueOf(StringsKt.K(id, "https://", false)) : null;
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.e(boolValueOf, bool)) {
                    if (!Intrinsics.e(id != null ? Boolean.valueOf(StringsKt.K(id, "http://", false)) : null, bool)) {
                        strF = in.swiggy.android.commons.utils.contextservice.c.f(cVar2, -1, -1, strF, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    }
                }
                aVar.b.f(strF);
            }
        }
        if (((dashItem == null || (alternatives2 = dashItem.getAlternatives()) == null) ? 0 : alternatives2.size()) > 0) {
            fVar.s.f(((in.swiggy.android.dash.alternativeselection.list.a) observableArrayList.get(0)).b.b);
            in.swiggy.android.dash.alternativeselection.list.a aVar2 = (in.swiggy.android.dash.alternativeselection.list.a) observableArrayList.get(0);
            c cVar3 = new c(fVar, 3);
            aVar2.getClass();
            aVar2.f40755a = cVar3;
        }
        fVar.C.f(((dashItem == null || (alternatives = dashItem.getAlternatives()) == null) ? 0 : alternatives.size()) <= 1 ? 4 : 0);
        fVar.q.f(cVar.r());
        fVar.r.f(cVar.s());
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final int u1() {
        return i.fragment_alternative_selection;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final Object v1() {
        f fVar = this.R;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("alternativeSelectionFragmentViewModel");
        throw null;
    }
}
