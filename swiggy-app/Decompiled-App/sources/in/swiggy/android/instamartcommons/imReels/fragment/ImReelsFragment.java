package in.swiggy.android.instamartcommons.imReels.fragment;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.i0;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.lazy.layout.p1;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w1;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.upstream.cache.p;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.bindingadapters.h0;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.discovery.usecases.a1;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.instamart.config.ImReelSneakPeekTriggerMode;
import in.swiggy.android.instamart.config.l;
import in.swiggy.android.instamart.config.v;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.mndutils.navigation.w4;
import in.swiggy.android.mndutils.navigation.x4;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamartcommons/imReels/fragment/ImReelsFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/instamartcommons/imReels/fragment/k;", "Lin/swiggy/android/instamartcommons/databinding/d;", "<init>", "()V", "in/swiggy/android/instamartcommons/imReels/fragment/f", "instamart-commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImReelsFragment extends BaseFragment {
    public static final f b2;
    public static final /* synthetic */ kotlin.reflect.k[] c2;
    public dagger.a A0;
    public dagger.a A1;
    public dagger.a C0;
    public dagger.a C1;
    public final Lazy T1;
    public boolean U1;
    public int V1;
    public h0 W1;
    public final Lazy X1;
    public final Lazy Y1;
    public final a1 Z1;
    public final f a2;
    public final in.swiggy.android.commonapp.navigator.a c0;
    public dagger.a c1;
    public dagger.a e1;
    public dagger.a g1;
    public dagger.a p0;
    public dagger.a p1;
    public dagger.a x1;
    public dagger.a y1;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(ImReelsFragment.class, "bundle", "getBundle()Lin/swiggy/android/instamartcommons/imReels/model/ImReelsFragmentBundle;", 0);
        q.f87457a.getClass();
        c2 = new kotlin.reflect.k[]{mutablePropertyReference1Impl};
        b2 = new f();
        q.a(ImReelsFragment.class).f();
    }

    public ImReelsFragment() {
        super(in.swiggy.android.instamartcommons.e.fragment_video_feed, q.a(k.class));
        this.c0 = new in.swiggy.android.commonapp.navigator.a(28);
        this.T1 = LazyKt.lazy(new b(this, 1));
        this.X1 = LazyKt.lazy(new b(this, 9));
        this.Y1 = LazyKt.lazy(new b(this, 10));
        this.Z1 = new a1(this, 3);
        this.a2 = new f();
    }

    public final dagger.a A1() {
        dagger.a aVar = this.p0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("playerImpl");
        throw null;
    }

    public final in.swiggy.android.instamartcommons.imReels.sneakpeek.b B1() {
        return (in.swiggy.android.instamartcommons.imReels.sneakpeek.b) this.X1.getF87262a();
    }

    public final in.swiggy.android.instamartcommons.imReels.adapter.c C1() {
        return (in.swiggy.android.instamartcommons.imReels.adapter.c) this.T1.getF87262a();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "instamart-reels";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        in.swiggy.android.instamartcommons.imReels.player.d dVar = (in.swiggy.android.instamartcommons.imReels.player.d) A1().get();
        ArrayList arrayList = dVar.f55196a;
        ArrayList arrayList2 = dVar.b;
        for (int i2 = 0; i2 < 2; i2++) {
            dVar.a(i2);
        }
        dVar.q.clear();
        dVar.r.clear();
        dVar.s.clear();
        dVar.f55200f.removeCallbacksAndMessages(null);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.commonsui.exoplayer.f) it.next()).a();
        }
        arrayList2.clear();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((r) it2.next()).release();
        }
        arrayList.clear();
        dVar.u.clear();
        u.m(-1, 0, 6, dVar.v);
        dVar.f55198d = null;
        dVar.f55199e = null;
        dVar.f55197c = null;
        dVar.f55201g = null;
        dVar.f55202h = null;
        dVar.f55203i = null;
        dVar.f55207m = null;
        dVar.n = null;
        dVar.f55204j = null;
        dVar.f55205k = null;
        dVar.f55206l = null;
        n.h(dVar.o, null);
        dVar.p.clear();
        int i3 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.f78017a - 1;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.f78017a = i3;
        if (i3 == 0) {
            p pVar = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.b;
            if (pVar != null) {
                pVar.k();
            }
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.b = null;
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        in.swiggy.android.instamartcommons.imReels.player.d dVar = (in.swiggy.android.instamartcommons.imReels.player.d) A1().get();
        r1 r1Var = new r1(10);
        dVar.getClass();
        dVar.f55206l = Float.valueOf(kotlin.ranges.r.c(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
        dVar.f55205k = r1Var;
        h0 h0Var = this.W1;
        if (h0Var != null) {
            ((in.swiggy.android.instamartcommons.databinding.d) t1()).H.k(h0Var);
        }
        this.W1 = null;
        in.swiggy.android.instamartcommons.imReels.sneakpeek.b bVarB1 = B1();
        bVarB1.n = true;
        bVarB1.f55221m = false;
        bVarB1.b();
        bVarB1.f55218j = null;
        bVarB1.f55219k = null;
        ((k) u1()).B.c(this.Z1);
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((k) u1()).G = false;
        Iterator it = ((in.swiggy.android.instamartcommons.imReels.player.d) A1().get()).f55196a.iterator();
        while (it.hasNext()) {
            ((r) it.next()).pause();
        }
        in.swiggy.android.instamartcommons.imReels.adapter.c cVarC1 = C1();
        int i2 = cVarC1.f55128h;
        RecyclerView recyclerView = cVarC1.f55131k;
        w1 w1VarL = recyclerView != null ? recyclerView.L(i2) : null;
        in.swiggy.android.instamartcommons.imReels.adapter.b bVar = w1VarL instanceof in.swiggy.android.instamartcommons.imReels.adapter.b ? (in.swiggy.android.instamartcommons.imReels.adapter.b) w1VarL : null;
        if (bVar != null) {
            bVar.Q(null);
        }
        B1().b();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        int i2;
        super.onResume();
        ((k) u1()).G = true;
        if (this.U1) {
            in.swiggy.android.instamartcommons.imReels.player.d dVar = (in.swiggy.android.instamartcommons.imReels.player.d) A1().get();
            in.swiggy.android.instamartcommons.imReels.adapter.c cVar = dVar.f55199e;
            if (cVar != null && (i2 = cVar.f55128h) >= 0 && i2 < dVar.u.size()) {
                r rVar = (r) dVar.f55196a.get(i2 % 2);
                in.swiggy.android.instamartcommons.imReels.adapter.c cVar2 = dVar.f55199e;
                if (cVar2 != null) {
                    cVar2.w(rVar, i2, false);
                }
            }
            in.swiggy.android.instamartcommons.imReels.player.d dVar2 = (in.swiggy.android.instamartcommons.imReels.player.d) A1().get();
            in.swiggy.android.instamartcommons.imReels.adapter.c cVar3 = dVar2.f55199e;
            if (cVar3 != null) {
                dVar2.c(cVar3.f55128h, true);
            }
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        ((k) u1()).f57508a = getArguments();
        super.onViewCreated(view, bundle);
        IFeatureFlags iFeatureFlags = ((k) u1()).p;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        Resources resources = getResources();
        resources.getClass();
        dagger.a aVar = ((k) u1()).f55172j;
        if (aVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.instamart.config.u uVarB = in.swiggy.android.utils.toolargetool.d.B(iFeatureFlags, resources, (in.swiggy.android.commonsui.utils.dls.j) obj);
        v vVar = uVarB.f53447a;
        int i2 = vVar.f53448a;
        String str = uVarB.b;
        if (str != null) {
            AppCompatImageView appCompatImageView = ((in.swiggy.android.instamartcommons.databinding.d) t1()).B.w;
            appCompatImageView.getClass();
            int i3 = vVar.b;
            ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
            layoutParams.width = i2;
            layoutParams.height = i3;
            appCompatImageView.setLayoutParams(layoutParams);
            AppCompatImageView appCompatImageView2 = ((in.swiggy.android.instamartcommons.databinding.d) t1()).z.x;
            appCompatImageView2.getClass();
            ViewGroup.LayoutParams layoutParams2 = appCompatImageView2.getLayoutParams();
            layoutParams2.width = i2;
            layoutParams2.height = i3;
            appCompatImageView2.setLayoutParams(layoutParams2);
            DlsTextView dlsTextView = ((in.swiggy.android.instamartcommons.databinding.d) t1()).B.y;
            dlsTextView.getClass();
            int i4 = vVar.f53449c;
            ViewGroup.LayoutParams layoutParams3 = dlsTextView.getLayoutParams();
            layoutParams3.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams.topMargin = i4;
            dlsTextView.setLayoutParams(marginLayoutParams);
            DlsTextView dlsTextView2 = ((in.swiggy.android.instamartcommons.databinding.d) t1()).z.y;
            dlsTextView2.getClass();
            int i5 = vVar.f53450d;
            ViewGroup.LayoutParams layoutParams4 = dlsTextView2.getLayoutParams();
            layoutParams4.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
            marginLayoutParams2.topMargin = i5;
            dlsTextView2.setLayoutParams(marginLayoutParams2);
            dagger.a aVar2 = ((k) u1()).f55173k;
            if (aVar2 == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            Object obj2 = aVar2.get();
            obj2.getClass();
            in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj2, R.color.transparent, true, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
            for (AppCompatImageView appCompatImageView3 : a0.j(((in.swiggy.android.instamartcommons.databinding.d) t1()).B.w, ((in.swiggy.android.instamartcommons.databinding.d) t1()).z.x)) {
                appCompatImageView3.getClass();
                gVarC.a(str, appCompatImageView3, this.a2);
            }
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ImReelsFragment$observeCartAndGridUpdates$1(this, null), 3);
        ((k) u1()).R.observe(getViewLifecycleOwner(), new m(new d(this, 2)));
        final int i6 = 0;
        ((in.swiggy.android.instamartcommons.databinding.d) t1()).x.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.instamartcommons.imReels.fragment.c
            public final /* synthetic */ ImReelsFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                i0 onBackPressedDispatcher;
                int i7 = i6;
                ImReelsFragment imReelsFragment = this.b;
                switch (i7) {
                    case 0:
                        f fVar = ImReelsFragment.b2;
                        FragmentActivity activity = imReelsFragment.getActivity();
                        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                            onBackPressedDispatcher.c();
                            break;
                        }
                        break;
                    default:
                        f fVar2 = ImReelsFragment.b2;
                        ((k) imReelsFragment.u1()).H = !((k) imReelsFragment.u1()).H;
                        in.swiggy.android.instamartcommons.imReels.player.d dVar = (in.swiggy.android.instamartcommons.imReels.player.d) imReelsFragment.A1().get();
                        boolean z = ((k) imReelsFragment.u1()).H;
                        dVar.getClass();
                        in.swiggy.android.instamartcommons.imReels.player.d.x = z ? 0.0f : 1.0f;
                        Iterator it = dVar.f55196a.iterator();
                        while (it.hasNext()) {
                            ((r) it.next()).T(z ? 0.0f : 1.0f);
                        }
                        ((in.swiggy.android.instamartcommons.databinding.d) imReelsFragment.t1()).C.setIcon(((k) imReelsFragment.u1()).H ? Icon.UNMUTE_16_DP : Icon.MUTE_16_DP);
                        break;
                }
            }
        });
        final int i7 = 1;
        if (in.swiggy.android.instamartcommons.imReels.player.d.x == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            ((in.swiggy.android.instamartcommons.databinding.d) t1()).C.setIcon(Icon.UNMUTE_16_DP);
            ((k) u1()).H = true;
        }
        ((in.swiggy.android.instamartcommons.databinding.d) t1()).D.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.instamartcommons.imReels.fragment.c
            public final /* synthetic */ ImReelsFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                i0 onBackPressedDispatcher;
                int i8 = i7;
                ImReelsFragment imReelsFragment = this.b;
                switch (i8) {
                    case 0:
                        f fVar = ImReelsFragment.b2;
                        FragmentActivity activity = imReelsFragment.getActivity();
                        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                            onBackPressedDispatcher.c();
                            break;
                        }
                        break;
                    default:
                        f fVar2 = ImReelsFragment.b2;
                        ((k) imReelsFragment.u1()).H = !((k) imReelsFragment.u1()).H;
                        in.swiggy.android.instamartcommons.imReels.player.d dVar = (in.swiggy.android.instamartcommons.imReels.player.d) imReelsFragment.A1().get();
                        boolean z = ((k) imReelsFragment.u1()).H;
                        dVar.getClass();
                        in.swiggy.android.instamartcommons.imReels.player.d.x = z ? 0.0f : 1.0f;
                        Iterator it = dVar.f55196a.iterator();
                        while (it.hasNext()) {
                            ((r) it.next()).T(z ? 0.0f : 1.0f);
                        }
                        ((in.swiggy.android.instamartcommons.databinding.d) imReelsFragment.t1()).C.setIcon(((k) imReelsFragment.u1()).H ? Icon.UNMUTE_16_DP : Icon.MUTE_16_DP);
                        break;
                }
            }
        });
        dagger.a aVar3 = this.C0;
        if (aVar3 == null) {
            Intrinsics.l("discoveryNavigatorService");
            throw null;
        }
        Object obj3 = aVar3.get();
        obj3.getClass();
        x4 x4Var = (x4) obj3;
        dagger.a aVar4 = this.c1;
        if (aVar4 == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        Object obj4 = aVar4.get();
        obj4.getClass();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        w4 w4Var = new w4(x4Var, (in.swiggy.android.discovery.services.a) obj4, viewLifecycleOwner2, null);
        w4Var.e(((k) u1()).y);
        dagger.a aVar5 = this.e1;
        if (aVar5 == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        w4Var.d(((in.swiggy.android.mndutils.interfaces.p) aVar5.get()).f());
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new ImReelsFragment$listenCartFailures$1(this, null), 3);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment
    public final void x1(View view) {
        int i2;
        int i3;
        view.getClass();
        in.swiggy.android.instamartcommons.imReels.player.d dVar = (in.swiggy.android.instamartcommons.imReels.player.d) A1().get();
        Context context = view.getContext();
        context.getClass();
        dVar.getClass();
        ArrayList arrayList = dVar.f55196a;
        dVar.f55198d = context.getApplicationContext();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i2 = 1;
            i3 = 2;
            if (i5 >= 2) {
                break;
            }
            com.google.android.exoplayer2.j.a(1000, 0, "bufferForPlaybackMs", "0");
            com.google.android.exoplayer2.j.a(2000, 0, "bufferForPlaybackAfterRebufferMs", "0");
            com.google.android.exoplayer2.j.a(2000, 1000, "minBufferMs", "bufferForPlaybackMs");
            com.google.android.exoplayer2.j.a(2000, 2000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            com.google.android.exoplayer2.j.a(30000, 2000, "maxBufferMs", "minBufferMs");
            com.google.android.exoplayer2.j jVar = new com.google.android.exoplayer2.j(new com.google.android.exoplayer2.upstream.n(), 2000, 30000, 1000, 2000);
            com.google.android.exoplayer2.k kVar = new com.google.android.exoplayer2.k(context);
            kVar.f17877c = true;
            com.google.android.exoplayer2.q qVar = new com.google.android.exoplayer2.q(context, kVar);
            com.google.android.exoplayer2.util.c.i(true ^ qVar.s);
            qVar.f18106f = new com.google.android.exoplayer2.m(jVar, i4);
            e0 e0VarA = qVar.a();
            e0VarA.T(in.swiggy.android.instamartcommons.imReels.player.d.x);
            in.swiggy.android.commonsui.exoplayer.f fVar = new in.swiggy.android.commonsui.exoplayer.f(e0VarA, new in.swiggy.android.dls.compose.filterchip.c(dVar, 26));
            dVar.b.add(fVar);
            e0VarA.f17199l.a(new in.swiggy.android.instamartcommons.imReels.player.b(dVar, i5, e0VarA, fVar));
            arrayList.add(e0VarA);
            i5++;
        }
        if (dVar.f55197c == null) {
            Context applicationContext = context.getApplicationContext();
            if (in.swiggy.android.widget.rxcards.viewmodels.rdg.h.b == null) {
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.b = new p(new File(applicationContext.getCacheDir(), "video_feed_cache"), new com.google.android.exoplayer2.upstream.cache.n(104857600L), new com.google.android.exoplayer2.database.b(applicationContext), false);
            }
            p pVar = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.b;
            if (pVar != null) {
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.f78017a++;
                com.google.android.exoplayer2.util.r rVar = new com.google.android.exoplayer2.util.r(4, false);
                rVar.b = pVar;
                rVar.f19748d = new p1();
                rVar.f19746a = 2;
                dVar.f55197c = rVar;
            }
        }
        dagger.a aVar = this.x1;
        if (aVar == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) obj;
        dagger.a aVar2 = this.y1;
        if (aVar2 == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        Object obj2 = aVar2.get();
        obj2.getClass();
        in.swiggy.android.repositories.interfaces.b bVar = (in.swiggy.android.repositories.interfaces.b) obj2;
        dagger.a aVar3 = this.p1;
        if (aVar3 == null) {
            Intrinsics.l("newRelic");
            throw null;
        }
        Object obj3 = aVar3.get();
        obj3.getClass();
        in.swiggy.android.analytics.newrelic.b bVar2 = (in.swiggy.android.analytics.newrelic.b) obj3;
        if (Boolean.parseBoolean(sharedPreferences.getString("migration_to_imagekit_flag", "true"))) {
            in.swiggy.android.instamartcommons.imReels.player.c cVar = new in.swiggy.android.instamartcommons.imReels.player.c(sharedPreferences, bVar, bVar2);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((r) it.next()).k0(cVar);
            }
        }
        in.swiggy.android.instamartcommons.imReels.adapter.c cVarC1 = C1();
        cVarC1.getClass();
        dVar.f55199e = cVarC1;
        dVar.f55201g = new e(this, i3);
        dVar.f55202h = new d(this, i4);
        dVar.f55203i = new e(this, i4);
        dVar.f55207m = new e(this, i2);
        dVar.f55204j = new d(this, i2);
        l lVar = B1().b;
        if (lVar.f53423a && lVar.f53425d == ImReelSneakPeekTriggerMode.THRESHOLD_PERCENTAGE) {
            float fC = kotlin.ranges.r.c((float) B1().b.f53427f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            d dVar2 = new d(this, 3);
            dVar.f55206l = Float.valueOf(kotlin.ranges.r.c(fC, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
            dVar.f55205k = dVar2;
        }
        dVar.n = new a(this);
        ViewPager2 viewPager2 = (ViewPager2) this.Y1.getF87262a();
        viewPager2.setOrientation(1);
        viewPager2.setOffscreenPageLimit(1);
        viewPager2.setAdapter(C1());
        in.swiggy.android.instamartcommons.imReels.sneakpeek.b bVarB1 = B1();
        FrameLayout frameLayout = ((in.swiggy.android.instamartcommons.databinding.d) t1()).E;
        frameLayout.getClass();
        bVarB1.getClass();
        bVarB1.n = false;
        bVarB1.f55218j = viewPager2;
        bVarB1.f55219k = frameLayout;
        k kVar2 = (k) u1();
        in.swiggy.android.instamartcommons.imReels.adapter.c cVarC2 = C1();
        Object obj4 = A1().get();
        obj4.getClass();
        viewPager2.f(new h(kVar2, cVarC2, (in.swiggy.android.instamartcommons.imReels.player.d) obj4));
        h0 h0Var = new h0(1, this, viewPager2);
        this.W1 = h0Var;
        viewPager2.f(h0Var);
        viewPager2.post(new in.swiggy.android.imPdp.views.g(7, this, viewPager2));
        ((k) u1()).B.a(this.Z1);
    }
}
