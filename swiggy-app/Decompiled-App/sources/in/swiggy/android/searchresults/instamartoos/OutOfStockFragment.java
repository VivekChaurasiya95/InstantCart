package in.swiggy.android.searchresults.instamartoos;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.dynamite.f;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.j;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.searchcommons.n;
import in.swiggy.android.searchresults.databinding.b;
import in.swiggy.android.searchresults.k;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.instamart.item.kit.marker.c;
import in.swiggy.android.widget.instamart.item.kit.marker.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/searchresults/instamartoos/OutOfStockFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/searchresults/instamartoos/a;", "Lin/swiggy/android/searchresults/databinding/b;", "<init>", "()V", "searchresults"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OutOfStockFragment extends BaseBottomSheetDialogFragment<a, b> {
    public static final /* synthetic */ int b2 = 0;
    public final n Z1;
    public List a2;

    public OutOfStockFragment() {
        super(k.fragment_out_of_stock, q.a(a.class));
        this.Z1 = new n();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        f.t0(this);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        boolean z;
        Object obj;
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light));
        a aVar = (a) E1();
        Bundle arguments = getArguments();
        aVar.getClass();
        Object obj2 = arguments != null ? arguments.get("parentWidgetData") : null;
        aVar.o = obj2 instanceof HashMap ? (HashMap) obj2 : null;
        Object obj3 = arguments != null ? arguments.get("parentData") : null;
        aVar.p = obj3 instanceof ArrayList ? (ArrayList) obj3 : null;
        if (arguments != null && (obj = arguments.get("itemType")) != null) {
            obj.toString();
        }
        a aVar2 = (a) E1();
        List list = this.a2;
        aVar2.n = list instanceof ArrayList ? (ArrayList) list : null;
        if (((a) E1()).n != null) {
            a aVar3 = (a) E1();
            ArrayList arrayList = aVar3.f64066m;
            arrayList.clear();
            Iterable iterable = aVar3.n;
            if (iterable == null) {
                iterable = EmptyList.f87280a;
            }
            HashMap map = aVar3.o;
            if (map != null) {
            }
            HashMap map2 = new HashMap();
            kotlin.jvm.internal.f fVarA = q.a(c.class);
            WidgetVariant widgetVariant = WidgetVariant.VARIANT_INSTAMART_SEARCH;
            map2.put(fVarA, widgetVariant);
            map2.put(q.a(u.class), widgetVariant);
            in.swiggy.android.commons.utils.contextservice.c cVar = aVar3.f64063j;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
            float fT = bVar.t();
            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                z = false;
            } else {
                j jVar = bVar.b;
                z = l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
            }
            if (z) {
                map2.put(q.a(d.class), WidgetVariant.VARIANT_SPLIT_CARD_ITEM_HALF_CARD);
            }
            int i2 = 0;
            for (Object obj4 : iterable) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj4;
                dagger.a aVar4 = aVar3.f64059f;
                if (aVar4 == null) {
                    Intrinsics.l("viewModelFactory");
                    throw null;
                }
                Object obj5 = aVar4.get();
                obj5.getClass();
                in.swiggy.android.mvvm.base.a aVarC = ((in.swiggy.android.viewmodelfactoryutils.l) obj5).c(i2, listingCardEntity, arrayList, map2, BusinessLine.Instamart, new in.swiggy.android.nux.loginsignup.ui.otp.a(aVar3, 29), aVar3.o);
                if (aVarC != null) {
                    arrayList.add(aVarC);
                }
                i2 = i3;
            }
        } else {
            dismiss();
        }
        a aVar5 = (a) E1();
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString(EntityTileTextContainer.TITLE)) == null) {
            string = "";
        }
        aVar5.getClass();
        aVar5.f64065l.f(string);
        a aVar6 = (a) E1();
        in.swiggy.android.analytics.gtm.c cVarR3 = aVar6.R3("impression-oos-half-card-widget", aVar6.p, aVar6.o);
        in.swiggy.android.analytics.interfaces.a aVar7 = aVar6.f64057d;
        if (aVar7 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        aVar7.a(cVarR3);
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        a aVar = (a) E1();
        in.swiggy.android.analytics.gtm.c cVarR3 = aVar.R3("click-close-oos-half-card", aVar.p, aVar.o);
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f64057d;
        if (aVar2 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        aVar2.d(cVarR3);
        super.onDismiss(dialogInterface);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((b) D1()).y.l(new androidx.recyclerview.widget.u(this, 28));
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final boolean y1() {
        return true;
    }
}
