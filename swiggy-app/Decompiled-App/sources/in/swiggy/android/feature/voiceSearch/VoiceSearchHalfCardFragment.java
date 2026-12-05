package in.swiggy.android.feature.voiceSearch;

import android.os.Bundle;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.composer.feature.voiceSearch.data.VoiceSearchStates;
import in.swiggy.android.foodcommons.databinding.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/feature/voiceSearch/VoiceSearchHalfCardFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/feature/voiceSearch/viewmodels/c;", "Lin/swiggy/android/foodcommons/databinding/f;", "", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", "foodcommons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VoiceSearchHalfCardFragment extends BaseBottomSheetDialogFragment<in.swiggy.android.feature.voiceSearch.viewmodels.c, f> {
    public final /* synthetic */ in.swiggy.android.mxn.feature.floatingwidget.view.a Z1;
    public final e a2;
    public final e b2;
    public final e c2;
    public Function2 d2;
    public final e e2;
    public final in.swiggy.android.permission.e f2;
    public in.swiggy.android.commons.utils.a g2;
    public in.swiggy.android.commoninterfaces.a h2;
    public in.swiggy.android.differentialapps.b i2;
    public final d j2;
    public final in.swiggy.android.feature.landing.service.a k2;
    public final d l2;
    public static final /* synthetic */ k[] n2 = {new MutablePropertyReference1Impl(VoiceSearchHalfCardFragment.class, "screenName", "getScreenName()Ljava/lang/String;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, VoiceSearchHalfCardFragment.class, "isImPage", "isImPage()Z", 0), new MutablePropertyReference1Impl(VoiceSearchHalfCardFragment.class, "parentData", "getParentData()Ljava/util/ArrayList;", 0), new MutablePropertyReference1Impl(VoiceSearchHalfCardFragment.class, "isShoppingListFlow", "isShoppingListFlow()Z", 0)};
    public static final e m2 = new e(17);

    /* JADX WARN: Type inference failed for: r0v10, types: [in.swiggy.android.feature.voiceSearch.d] */
    /* JADX WARN: Type inference failed for: r0v8, types: [in.swiggy.android.feature.voiceSearch.d] */
    public VoiceSearchHalfCardFragment() {
        super(in.swiggy.android.foodcommons.f.fragment_bottom_sheet_voice, q.a(in.swiggy.android.feature.voiceSearch.viewmodels.c.class));
        this.Z1 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(5);
        this.a2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.b2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.c2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.d2 = new in.swiggy.android.dosplitbill.presentation.ui.c(6);
        this.e2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.f2 = new in.swiggy.android.permission.e(this, z.c("android.permission.RECORD_AUDIO"));
        final int i2 = 0;
        this.j2 = new Function1(this) { // from class: in.swiggy.android.feature.voiceSearch.d
            public final /* synthetic */ VoiceSearchHalfCardFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = this.b;
                switch (i3) {
                    case 0:
                        String str = (String) obj;
                        e eVar = VoiceSearchHalfCardFragment.m2;
                        str.getClass();
                        if (voiceSearchHalfCardFragment.N1()) {
                            MutableLiveData mutableLiveData = ((in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1()).u;
                            Collection collection = (List) mutableLiveData.getValue();
                            if (collection == null) {
                                collection = EmptyList.f87280a;
                            }
                            mutableLiveData.postValue(CollectionsKt.j0(z.c(str), collection));
                            voiceSearchHalfCardFragment.l2.invoke(z.c(str));
                        } else {
                            ((in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1()).W3(str, voiceSearchHalfCardFragment.L1(), true, voiceSearchHalfCardFragment.M1());
                        }
                        break;
                    default:
                        List list = (List) obj;
                        e eVar2 = VoiceSearchHalfCardFragment.m2;
                        list.getClass();
                        ((in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1()).e4(VoiceSearchStates.VOICE_COMPLETE);
                        com.bumptech.glide.f.n(1000L, new in.swiggy.android.feature.home.b(13, list, voiceSearchHalfCardFragment));
                        break;
                }
                return Unit.f87273a;
            }
        };
        this.k2 = new in.swiggy.android.feature.landing.service.a(this, 16);
        final int i3 = 1;
        this.l2 = new Function1(this) { // from class: in.swiggy.android.feature.voiceSearch.d
            public final /* synthetic */ VoiceSearchHalfCardFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = this.b;
                switch (i4) {
                    case 0:
                        String str = (String) obj;
                        e eVar = VoiceSearchHalfCardFragment.m2;
                        str.getClass();
                        if (voiceSearchHalfCardFragment.N1()) {
                            MutableLiveData mutableLiveData = ((in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1()).u;
                            Collection collection = (List) mutableLiveData.getValue();
                            if (collection == null) {
                                collection = EmptyList.f87280a;
                            }
                            mutableLiveData.postValue(CollectionsKt.j0(z.c(str), collection));
                            voiceSearchHalfCardFragment.l2.invoke(z.c(str));
                        } else {
                            ((in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1()).W3(str, voiceSearchHalfCardFragment.L1(), true, voiceSearchHalfCardFragment.M1());
                        }
                        break;
                    default:
                        List list = (List) obj;
                        e eVar2 = VoiceSearchHalfCardFragment.m2;
                        list.getClass();
                        ((in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1()).e4(VoiceSearchStates.VOICE_COMPLETE);
                        com.bumptech.glide.f.n(1000L, new in.swiggy.android.feature.home.b(13, list, voiceSearchHalfCardFragment));
                        break;
                }
                return Unit.f87273a;
            }
        };
    }

    public final String L1() {
        return (String) this.a2.getValue(this, n2[0]);
    }

    public final boolean M1() {
        return ((Boolean) this.b2.getValue(this, n2[1])).booleanValue();
    }

    public final boolean N1() {
        return ((Boolean) this.e2.getValue(this, n2[3])).booleanValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        ((in.swiggy.android.feature.voiceSearch.viewmodels.c) E1()).d4();
        super.onDestroy();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        dismiss();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        if (StringsKt.T(L1())) {
            dismissAllowingStateLoss();
        }
        in.swiggy.android.feature.voiceSearch.viewmodels.c cVar = (in.swiggy.android.feature.voiceSearch.viewmodels.c) E1();
        this.Z1.getClass();
        cVar.Y3(null);
        ((in.swiggy.android.feature.voiceSearch.viewmodels.c) E1()).getClass();
        ((in.swiggy.android.feature.voiceSearch.viewmodels.c) E1()).Z3(new in.swiggy.android.dls.compose.filterchip.c(this, 17));
        ((in.swiggy.android.feature.voiceSearch.viewmodels.c) E1()).V3(L1(), M1());
        ((in.swiggy.android.feature.voiceSearch.viewmodels.c) E1()).a4((ArrayList) this.c2.getValue(this, n2[2]));
        ((in.swiggy.android.feature.voiceSearch.viewmodels.c) E1()).b4(N1());
        ComposeView composeView = (ComposeView) view.findViewById(in.swiggy.android.foodcommons.e.voiceHalfCard);
        composeView.setViewCompositionStrategy(n2.f8101a);
        composeView.setContent(new androidx.compose.runtime.internal.f(new c(this, composeView, 0), true, -1334382121));
        ((in.swiggy.android.feature.voiceSearch.viewmodels.c) E1()).U3();
    }
}
