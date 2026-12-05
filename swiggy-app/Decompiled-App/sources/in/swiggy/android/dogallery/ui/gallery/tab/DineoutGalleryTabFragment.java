package in.swiggy.android.dogallery.ui.gallery.tab;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.compose.foundation.gestures.v;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.v0;
import com.facebook.appevents.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.dogallery.databinding.h;
import in.swiggy.android.dogallery.f;
import in.swiggy.android.mvvm.services.k;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/dogallery/ui/gallery/tab/DineoutGalleryTabFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/dogallery/viewmodel/a;", "Lin/swiggy/android/dogallery/databinding/h;", "<init>", "()V", "do-gallery"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutGalleryTabFragment extends BaseFragment {
    public static final /* synthetic */ int C0 = 0;
    public v A0;
    public List c0;
    public BusinessLine p0;

    public DineoutGalleryTabFragment() {
        super(f.fragment_dineout_gallery_tab, q.a(in.swiggy.android.dogallery.viewmodel.a.class));
        this.c0 = EmptyList.f87280a;
        this.p0 = BusinessLine.Dineout;
    }

    public final void A1(int i2) {
        d1 layoutManager = ((h) t1()).w.getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager == null) {
            gridLayoutManager = new GridLayoutManager(requireContext(), i2);
            ((h) t1()).w.setLayoutManager(gridLayoutManager);
        }
        if (gridLayoutManager.F != i2) {
            gridLayoutManager.H1(i2);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        if (!isAdded() || getView() == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        int i2 = c.E(contextRequireContext) ? 4 : 2;
        int i3 = getResources().getDisplayMetrics().widthPixels;
        A1(i2);
        v0 adapter = ((h) t1()).w.getAdapter();
        in.swiggy.android.dogallery.ui.gallery.c cVar = adapter instanceof in.swiggy.android.dogallery.ui.gallery.c ? (in.swiggy.android.dogallery.ui.gallery.c) adapter : null;
        if (cVar != null) {
            if (i3 == cVar.f47117j && i2 == cVar.f47115h) {
                return;
            }
            cVar.f47117j = i3;
            cVar.f47115h = i2;
            cVar.h();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        int i2 = c.E(contextRequireContext) ? 4 : 2;
        A1(i2);
        List list = this.c0;
        BusinessLine businessLine = this.p0;
        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) ((in.swiggy.android.dogallery.viewmodel.a) u1()).f47144f.getF87262a();
        k kVar = ((in.swiggy.android.dogallery.viewmodel.a) u1()).f47143e;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        in.swiggy.android.dogallery.ui.gallery.c cVar = new in.swiggy.android.dogallery.ui.gallery.c(list, businessLine, hVar, kVar, i2, new a(this, 0));
        cVar.f47117j = getResources().getDisplayMetrics().widthPixels;
        cVar.f47115h = i2;
        ((h) t1()).w.setAdapter(cVar);
    }
}
