package in.swiggy.android.dochatbot.ui;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.ContextThemeWrapper;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.appcompat.widget.s0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.z;
import androidx.work.impl.model.p;
import com.google.android.exoplayer2.ui.b0;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import in.swiggy.android.dash.timeline.list.viewModel.component.n;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.compose.filterchip.c;
import in.swiggy.android.dochatbot.d;
import in.swiggy.android.dochatbot.databinding.i;
import in.swiggy.android.dochatbot.e;
import in.swiggy.android.dochatbot.f;
import in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$LogoState;
import in.swiggy.android.dochatbot.viewmodels.o;
import in.swiggy.android.dochatbot.viewmodels.x;
import in.swiggy.android.mvvm.services.k;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/dochatbot/ui/ChatBotScreenFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/dochatbot/viewmodels/x;", "Lin/swiggy/android/dochatbot/databinding/i;", "<init>", "()V", "do-chat-bot"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ChatBotScreenFragment extends BaseFragment {
    public static final /* synthetic */ int g1 = 0;
    public int A0;
    public boolean C0;
    public k c0;
    public final HashMap c1;
    public boolean e1;
    public boolean p0;

    /* JADX INFO: renamed from: in.swiggy.android.dochatbot.ui.ChatBotScreenFragment$onViewCreated$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View currentFocus;
            ChatBotScreenFragment chatBotScreenFragment = (ChatBotScreenFragment) this.receiver;
            int i2 = ChatBotScreenFragment.g1;
            chatBotScreenFragment.A1();
            FragmentActivity activity = chatBotScreenFragment.getActivity();
            if (activity != null && (currentFocus = activity.getCurrentFocus()) != null) {
                currentFocus.clearFocus();
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.dochatbot.ui.ChatBotScreenFragment$onViewCreated$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            View currentFocus;
            ChatBotScreenFragment chatBotScreenFragment = (ChatBotScreenFragment) this.receiver;
            int i2 = ChatBotScreenFragment.g1;
            chatBotScreenFragment.A1();
            FragmentActivity activity = chatBotScreenFragment.getActivity();
            if (activity != null && (currentFocus = activity.getCurrentFocus()) != null) {
                currentFocus.clearFocus();
            }
            return Unit.f87273a;
        }
    }

    public ChatBotScreenFragment() {
        super(e.fragment_zeus_screen, q.a(x.class));
        this.c1 = new HashMap();
    }

    public final void A1() {
        try {
            SwiggyEditTextView swiggyEditTextView = ((i) t1()).w.x;
            swiggyEditTextView.getClass();
            com.facebook.appevents.internal.e.E(requireActivity(), swiggyEditTextView);
            swiggyEditTextView.clearFocus();
        } catch (Exception e2) {
            w.l("ZeusScreenFragment", e2);
            Object systemService = requireContext().getSystemService("input_method");
            systemService.getClass();
            ((InputMethodManager) systemService).hideSoftInputFromWindow(((i) t1()).f10142e.getWindowToken(), 0);
        }
    }

    public final void B1(boolean z) {
        if (this.e1) {
            return;
        }
        this.e1 = true;
        DLSLottieAnimationView dLSLottieAnimationView = ((i) t1()).B;
        dLSLottieAnimationView.setAnimation(f.do_bot_header);
        dLSLottieAnimationView.j();
        ConstraintLayout constraintLayout = ((i) t1()).z;
        constraintLayout.getClass();
        androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
        qVar.g(constraintLayout);
        qVar.e(d.iv_bot_logo, 3);
        qVar.e(d.iv_bot_logo, 4);
        qVar.e(d.iv_bot_logo, 6);
        qVar.e(d.iv_bot_logo, 7);
        qVar.x(d.iv_bot_logo, 0);
        qVar.h(d.iv_bot_logo, 3, d.app_bar_layout, 3);
        qVar.h(d.iv_bot_logo, 4, d.app_bar_layout, 4);
        qVar.n(d.iv_bot_logo).f9491e.y = 0.5f;
        qVar.h(d.iv_bot_logo, 6, 0, 6);
        qVar.h(d.iv_bot_logo, 7, 0, 7);
        k kVar = this.c0;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        int iN = kVar.n(g.dimen_40dp);
        qVar.k(d.iv_bot_logo, iN);
        qVar.j(d.iv_bot_logo, iN);
        if (z) {
            z.a(constraintLayout, null);
        }
        qVar.b(constraintLayout);
    }

    public final void C1(RecyclerView recyclerView, List list, boolean z, int i2) {
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, z));
        in.swiggy.android.dochatbot.adapter.a aVar = new in.swiggy.android.dochatbot.adapter.a(z ? 2 : 1);
        if (z) {
            list = CollectionsKt.n0(list);
        }
        aVar.f11495d.b(CollectionsKt.j0(list, list), null);
        recyclerView.setAdapter(aVar);
        E1(recyclerView, i2);
    }

    public final void D1() {
        ((i) t1()).w.x.requestFocus();
        Object systemService = requireContext().getSystemService("input_method");
        systemService.getClass();
        ((InputMethodManager) systemService).showSoftInput(((i) t1()).w.x, 1);
    }

    public final void E1(RecyclerView recyclerView, int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.c1;
        Runnable runnable = (Runnable) map.get(numValueOf);
        if (runnable != null) {
            ((Handler) ((x) u1()).s.getF87262a()).removeCallbacks(runnable);
        }
        map.put(Integer.valueOf(i2), new s0(recyclerView, i2, this));
        Runnable runnable2 = (Runnable) map.get(Integer.valueOf(i2));
        if (runnable2 != null) {
            ((Handler) ((x) u1()).s.getF87262a()).post(runnable2);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        if (this.C0) {
            A1();
        }
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        boolean z = this.C0;
        this.p0 = z;
        if (z) {
            A1();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.p0) {
            this.p0 = false;
            if (this.C0) {
                return;
            }
            ((i) t1()).w.x.requestFocus();
            final SwiggyEditTextView swiggyEditTextView = ((i) t1()).w.x;
            swiggyEditTextView.getClass();
            swiggyEditTextView.post(new Runnable() { // from class: in.swiggy.android.dochatbot.viewmodels.l
                @Override // java.lang.Runnable
                public final void run() {
                    EditText editText = swiggyEditTextView;
                    new Handler(Looper.getMainLooper()).postDelayed(new n(editText.getContext(), editText.getWindowToken(), editText, 0), 270L);
                    Editable text = editText.getText();
                    editText.setSelection(text != null ? text.length() : 0);
                }
            });
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        final int i2 = 3;
        ((x) u1()).V.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(12, new Function1(this) { // from class: in.swiggy.android.dochatbot.ui.a
            public final /* synthetic */ ChatBotScreenFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                int i4 = 1;
                ChatBotScreenFragment chatBotScreenFragment = this.b;
                switch (i3) {
                    case 0:
                        int i5 = ChatBotScreenFragment.g1;
                        ChatBotScreenFragmentViewModel$LogoState chatBotScreenFragmentViewModel$LogoState = (ChatBotScreenFragmentViewModel$LogoState) ((l) obj).a();
                        if (chatBotScreenFragmentViewModel$LogoState != null) {
                            int i6 = b.f45561a[chatBotScreenFragmentViewModel$LogoState.ordinal()];
                            if (i6 == 1) {
                                chatBotScreenFragment.B1(true);
                            } else if (i6 == 2) {
                                chatBotScreenFragment.B1(false);
                            } else {
                                if (i6 != 3) {
                                    p.j();
                                    return null;
                                }
                                chatBotScreenFragment.A1();
                                chatBotScreenFragment.e1 = false;
                                DLSLottieAnimationView dLSLottieAnimationView = ((i) chatBotScreenFragment.t1()).B;
                                dLSLottieAnimationView.setAnimation(f.do_bot_default_lottie);
                                dLSLottieAnimationView.j();
                                ConstraintLayout constraintLayout = ((i) chatBotScreenFragment.t1()).z;
                                constraintLayout.getClass();
                                androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
                                qVar.g(constraintLayout);
                                qVar.e(d.iv_bot_logo, 3);
                                qVar.e(d.iv_bot_logo, 4);
                                qVar.e(d.iv_bot_logo, 6);
                                qVar.e(d.iv_bot_logo, 7);
                                qVar.h(d.iv_bot_logo, 3, 0, 3);
                                qVar.h(d.iv_bot_logo, 4, d.ll_bot_greeting, 3);
                                qVar.h(d.iv_bot_logo, 6, 0, 6);
                                qVar.h(d.iv_bot_logo, 7, 0, 7);
                                qVar.n(d.iv_bot_logo).f9491e.X = 2;
                                k kVar = chatBotScreenFragment.c0;
                                if (kVar == null) {
                                    Intrinsics.l("resourceService");
                                    throw null;
                                }
                                int iN = kVar.n(g.dimen_75dp);
                                qVar.k(d.iv_bot_logo, iN);
                                qVar.j(d.iv_bot_logo, iN);
                                qVar.x(d.ll_bot_greeting, 0);
                                qVar.x(d.iv_bot_logo, 0);
                                qVar.x(d.shimmer_bot, 8);
                                int i7 = d.iv_bot_logo;
                                k kVar2 = chatBotScreenFragment.c0;
                                if (kVar2 == null) {
                                    Intrinsics.l("resourceService");
                                    throw null;
                                }
                                qVar.w(i7, 4, (int) kVar2.s(in.swiggy.android.dochatbot.b.dimen_16dp));
                                z.a(constraintLayout, null);
                                qVar.b(constraintLayout);
                            }
                        }
                        return Unit.f87273a;
                    case 1:
                        int i8 = ChatBotScreenFragment.g1;
                        if (((Unit) ((l) obj).a()) != null) {
                            chatBotScreenFragment.D1();
                        }
                        return Unit.f87273a;
                    case 2:
                        HashMap map = chatBotScreenFragment.c1;
                        int i9 = ChatBotScreenFragment.g1;
                        if (((Boolean) obj).booleanValue()) {
                            RecyclerView recyclerView = ((i) chatBotScreenFragment.t1()).E;
                            recyclerView.getClass();
                            chatBotScreenFragment.E1(recyclerView, 1);
                            RecyclerView recyclerView2 = ((i) chatBotScreenFragment.t1()).F;
                            recyclerView2.getClass();
                            chatBotScreenFragment.E1(recyclerView2, -1);
                        } else {
                            map.forEach(new in.swiggy.android.discovery.viewmodels.k(i4, new c(chatBotScreenFragment, 2)));
                            map.clear();
                        }
                        return Unit.f87273a;
                    default:
                        List list = (List) obj;
                        int i10 = ChatBotScreenFragment.g1;
                        RecyclerView recyclerView3 = ((i) chatBotScreenFragment.t1()).E;
                        recyclerView3.getClass();
                        chatBotScreenFragment.C1(recyclerView3, list == null ? EmptyList.f87280a : list, false, 1);
                        RecyclerView recyclerView4 = ((i) chatBotScreenFragment.t1()).F;
                        recyclerView4.getClass();
                        if (list == null) {
                            list = EmptyList.f87280a;
                        }
                        chatBotScreenFragment.C1(recyclerView4, list, true, -1);
                        return Unit.f87273a;
                }
            }
        }));
        DLSLottieAnimationView dLSLottieAnimationView = ((i) t1()).B;
        n nVar = new n(this, 21);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(dLSLottieAnimationView, nVar);
        ((i) t1()).f10142e.setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(new GestureDetector(requireContext(), new androidx.camera.view.impl.a(this, i2)), 8));
        com.google.android.gms.dynamic.d dVar = new com.google.android.gms.dynamic.d(this, 23);
        MutableLiveData mutableLiveData = ((x) u1()).Y;
        mutableLiveData.getClass();
        mutableLiveData.observe(this, new m(new in.swiggy.android.dinersone.ui.scenes.a(dVar, 25)));
        ((i) t1()).B.setOnClickListener(new b0(this, 24));
        final int i3 = 0;
        ((x) u1()).p0.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(12, new Function1(this) { // from class: in.swiggy.android.dochatbot.ui.a
            public final /* synthetic */ ChatBotScreenFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                int i5 = 1;
                ChatBotScreenFragment chatBotScreenFragment = this.b;
                switch (i4) {
                    case 0:
                        int i6 = ChatBotScreenFragment.g1;
                        ChatBotScreenFragmentViewModel$LogoState chatBotScreenFragmentViewModel$LogoState = (ChatBotScreenFragmentViewModel$LogoState) ((l) obj).a();
                        if (chatBotScreenFragmentViewModel$LogoState != null) {
                            int i7 = b.f45561a[chatBotScreenFragmentViewModel$LogoState.ordinal()];
                            if (i7 == 1) {
                                chatBotScreenFragment.B1(true);
                            } else if (i7 == 2) {
                                chatBotScreenFragment.B1(false);
                            } else {
                                if (i7 != 3) {
                                    p.j();
                                    return null;
                                }
                                chatBotScreenFragment.A1();
                                chatBotScreenFragment.e1 = false;
                                DLSLottieAnimationView dLSLottieAnimationView2 = ((i) chatBotScreenFragment.t1()).B;
                                dLSLottieAnimationView2.setAnimation(f.do_bot_default_lottie);
                                dLSLottieAnimationView2.j();
                                ConstraintLayout constraintLayout = ((i) chatBotScreenFragment.t1()).z;
                                constraintLayout.getClass();
                                androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
                                qVar.g(constraintLayout);
                                qVar.e(d.iv_bot_logo, 3);
                                qVar.e(d.iv_bot_logo, 4);
                                qVar.e(d.iv_bot_logo, 6);
                                qVar.e(d.iv_bot_logo, 7);
                                qVar.h(d.iv_bot_logo, 3, 0, 3);
                                qVar.h(d.iv_bot_logo, 4, d.ll_bot_greeting, 3);
                                qVar.h(d.iv_bot_logo, 6, 0, 6);
                                qVar.h(d.iv_bot_logo, 7, 0, 7);
                                qVar.n(d.iv_bot_logo).f9491e.X = 2;
                                k kVar = chatBotScreenFragment.c0;
                                if (kVar == null) {
                                    Intrinsics.l("resourceService");
                                    throw null;
                                }
                                int iN = kVar.n(g.dimen_75dp);
                                qVar.k(d.iv_bot_logo, iN);
                                qVar.j(d.iv_bot_logo, iN);
                                qVar.x(d.ll_bot_greeting, 0);
                                qVar.x(d.iv_bot_logo, 0);
                                qVar.x(d.shimmer_bot, 8);
                                int i8 = d.iv_bot_logo;
                                k kVar2 = chatBotScreenFragment.c0;
                                if (kVar2 == null) {
                                    Intrinsics.l("resourceService");
                                    throw null;
                                }
                                qVar.w(i8, 4, (int) kVar2.s(in.swiggy.android.dochatbot.b.dimen_16dp));
                                z.a(constraintLayout, null);
                                qVar.b(constraintLayout);
                            }
                        }
                        return Unit.f87273a;
                    case 1:
                        int i9 = ChatBotScreenFragment.g1;
                        if (((Unit) ((l) obj).a()) != null) {
                            chatBotScreenFragment.D1();
                        }
                        return Unit.f87273a;
                    case 2:
                        HashMap map = chatBotScreenFragment.c1;
                        int i10 = ChatBotScreenFragment.g1;
                        if (((Boolean) obj).booleanValue()) {
                            RecyclerView recyclerView = ((i) chatBotScreenFragment.t1()).E;
                            recyclerView.getClass();
                            chatBotScreenFragment.E1(recyclerView, 1);
                            RecyclerView recyclerView2 = ((i) chatBotScreenFragment.t1()).F;
                            recyclerView2.getClass();
                            chatBotScreenFragment.E1(recyclerView2, -1);
                        } else {
                            map.forEach(new in.swiggy.android.discovery.viewmodels.k(i5, new c(chatBotScreenFragment, 2)));
                            map.clear();
                        }
                        return Unit.f87273a;
                    default:
                        List list = (List) obj;
                        int i11 = ChatBotScreenFragment.g1;
                        RecyclerView recyclerView3 = ((i) chatBotScreenFragment.t1()).E;
                        recyclerView3.getClass();
                        chatBotScreenFragment.C1(recyclerView3, list == null ? EmptyList.f87280a : list, false, 1);
                        RecyclerView recyclerView4 = ((i) chatBotScreenFragment.t1()).F;
                        recyclerView4.getClass();
                        if (list == null) {
                            list = EmptyList.f87280a;
                        }
                        chatBotScreenFragment.C1(recyclerView4, list, true, -1);
                        return Unit.f87273a;
                }
            }
        }));
        SwiggyEditTextView swiggyEditTextView = ((i) t1()).w.x;
        swiggyEditTextView.getClass();
        swiggyEditTextView.setOnEditorActionListener(new o(new AnonymousClass2(0, this, ChatBotScreenFragment.class, "onSendClick", "onSendClick()V", 0), new AnonymousClass3(0, this, ChatBotScreenFragment.class, "onSendClick", "onSendClick()V", 0), 0));
        final int i4 = 1;
        ((i) t1()).w.x.setOnFocusChangeListener(new in.swiggy.android.docamerapaybill.fragments.g(this, i4));
        ((x) u1()).Z.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(12, new Function1(this) { // from class: in.swiggy.android.dochatbot.ui.a
            public final /* synthetic */ ChatBotScreenFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                int i6 = 1;
                ChatBotScreenFragment chatBotScreenFragment = this.b;
                switch (i5) {
                    case 0:
                        int i7 = ChatBotScreenFragment.g1;
                        ChatBotScreenFragmentViewModel$LogoState chatBotScreenFragmentViewModel$LogoState = (ChatBotScreenFragmentViewModel$LogoState) ((l) obj).a();
                        if (chatBotScreenFragmentViewModel$LogoState != null) {
                            int i8 = b.f45561a[chatBotScreenFragmentViewModel$LogoState.ordinal()];
                            if (i8 == 1) {
                                chatBotScreenFragment.B1(true);
                            } else if (i8 == 2) {
                                chatBotScreenFragment.B1(false);
                            } else {
                                if (i8 != 3) {
                                    p.j();
                                    return null;
                                }
                                chatBotScreenFragment.A1();
                                chatBotScreenFragment.e1 = false;
                                DLSLottieAnimationView dLSLottieAnimationView2 = ((i) chatBotScreenFragment.t1()).B;
                                dLSLottieAnimationView2.setAnimation(f.do_bot_default_lottie);
                                dLSLottieAnimationView2.j();
                                ConstraintLayout constraintLayout = ((i) chatBotScreenFragment.t1()).z;
                                constraintLayout.getClass();
                                androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
                                qVar.g(constraintLayout);
                                qVar.e(d.iv_bot_logo, 3);
                                qVar.e(d.iv_bot_logo, 4);
                                qVar.e(d.iv_bot_logo, 6);
                                qVar.e(d.iv_bot_logo, 7);
                                qVar.h(d.iv_bot_logo, 3, 0, 3);
                                qVar.h(d.iv_bot_logo, 4, d.ll_bot_greeting, 3);
                                qVar.h(d.iv_bot_logo, 6, 0, 6);
                                qVar.h(d.iv_bot_logo, 7, 0, 7);
                                qVar.n(d.iv_bot_logo).f9491e.X = 2;
                                k kVar = chatBotScreenFragment.c0;
                                if (kVar == null) {
                                    Intrinsics.l("resourceService");
                                    throw null;
                                }
                                int iN = kVar.n(g.dimen_75dp);
                                qVar.k(d.iv_bot_logo, iN);
                                qVar.j(d.iv_bot_logo, iN);
                                qVar.x(d.ll_bot_greeting, 0);
                                qVar.x(d.iv_bot_logo, 0);
                                qVar.x(d.shimmer_bot, 8);
                                int i9 = d.iv_bot_logo;
                                k kVar2 = chatBotScreenFragment.c0;
                                if (kVar2 == null) {
                                    Intrinsics.l("resourceService");
                                    throw null;
                                }
                                qVar.w(i9, 4, (int) kVar2.s(in.swiggy.android.dochatbot.b.dimen_16dp));
                                z.a(constraintLayout, null);
                                qVar.b(constraintLayout);
                            }
                        }
                        return Unit.f87273a;
                    case 1:
                        int i10 = ChatBotScreenFragment.g1;
                        if (((Unit) ((l) obj).a()) != null) {
                            chatBotScreenFragment.D1();
                        }
                        return Unit.f87273a;
                    case 2:
                        HashMap map = chatBotScreenFragment.c1;
                        int i11 = ChatBotScreenFragment.g1;
                        if (((Boolean) obj).booleanValue()) {
                            RecyclerView recyclerView = ((i) chatBotScreenFragment.t1()).E;
                            recyclerView.getClass();
                            chatBotScreenFragment.E1(recyclerView, 1);
                            RecyclerView recyclerView2 = ((i) chatBotScreenFragment.t1()).F;
                            recyclerView2.getClass();
                            chatBotScreenFragment.E1(recyclerView2, -1);
                        } else {
                            map.forEach(new in.swiggy.android.discovery.viewmodels.k(i6, new c(chatBotScreenFragment, 2)));
                            map.clear();
                        }
                        return Unit.f87273a;
                    default:
                        List list = (List) obj;
                        int i12 = ChatBotScreenFragment.g1;
                        RecyclerView recyclerView3 = ((i) chatBotScreenFragment.t1()).E;
                        recyclerView3.getClass();
                        chatBotScreenFragment.C1(recyclerView3, list == null ? EmptyList.f87280a : list, false, 1);
                        RecyclerView recyclerView4 = ((i) chatBotScreenFragment.t1()).F;
                        recyclerView4.getClass();
                        if (list == null) {
                            list = EmptyList.f87280a;
                        }
                        chatBotScreenFragment.C1(recyclerView4, list, true, -1);
                        return Unit.f87273a;
                }
            }
        }));
        final int i5 = 2;
        ((x) u1()).r.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(12, new Function1(this) { // from class: in.swiggy.android.dochatbot.ui.a
            public final /* synthetic */ ChatBotScreenFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = i5;
                int i7 = 1;
                ChatBotScreenFragment chatBotScreenFragment = this.b;
                switch (i6) {
                    case 0:
                        int i8 = ChatBotScreenFragment.g1;
                        ChatBotScreenFragmentViewModel$LogoState chatBotScreenFragmentViewModel$LogoState = (ChatBotScreenFragmentViewModel$LogoState) ((l) obj).a();
                        if (chatBotScreenFragmentViewModel$LogoState != null) {
                            int i9 = b.f45561a[chatBotScreenFragmentViewModel$LogoState.ordinal()];
                            if (i9 == 1) {
                                chatBotScreenFragment.B1(true);
                            } else if (i9 == 2) {
                                chatBotScreenFragment.B1(false);
                            } else {
                                if (i9 != 3) {
                                    p.j();
                                    return null;
                                }
                                chatBotScreenFragment.A1();
                                chatBotScreenFragment.e1 = false;
                                DLSLottieAnimationView dLSLottieAnimationView2 = ((i) chatBotScreenFragment.t1()).B;
                                dLSLottieAnimationView2.setAnimation(f.do_bot_default_lottie);
                                dLSLottieAnimationView2.j();
                                ConstraintLayout constraintLayout = ((i) chatBotScreenFragment.t1()).z;
                                constraintLayout.getClass();
                                androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
                                qVar.g(constraintLayout);
                                qVar.e(d.iv_bot_logo, 3);
                                qVar.e(d.iv_bot_logo, 4);
                                qVar.e(d.iv_bot_logo, 6);
                                qVar.e(d.iv_bot_logo, 7);
                                qVar.h(d.iv_bot_logo, 3, 0, 3);
                                qVar.h(d.iv_bot_logo, 4, d.ll_bot_greeting, 3);
                                qVar.h(d.iv_bot_logo, 6, 0, 6);
                                qVar.h(d.iv_bot_logo, 7, 0, 7);
                                qVar.n(d.iv_bot_logo).f9491e.X = 2;
                                k kVar = chatBotScreenFragment.c0;
                                if (kVar == null) {
                                    Intrinsics.l("resourceService");
                                    throw null;
                                }
                                int iN = kVar.n(g.dimen_75dp);
                                qVar.k(d.iv_bot_logo, iN);
                                qVar.j(d.iv_bot_logo, iN);
                                qVar.x(d.ll_bot_greeting, 0);
                                qVar.x(d.iv_bot_logo, 0);
                                qVar.x(d.shimmer_bot, 8);
                                int i10 = d.iv_bot_logo;
                                k kVar2 = chatBotScreenFragment.c0;
                                if (kVar2 == null) {
                                    Intrinsics.l("resourceService");
                                    throw null;
                                }
                                qVar.w(i10, 4, (int) kVar2.s(in.swiggy.android.dochatbot.b.dimen_16dp));
                                z.a(constraintLayout, null);
                                qVar.b(constraintLayout);
                            }
                        }
                        return Unit.f87273a;
                    case 1:
                        int i11 = ChatBotScreenFragment.g1;
                        if (((Unit) ((l) obj).a()) != null) {
                            chatBotScreenFragment.D1();
                        }
                        return Unit.f87273a;
                    case 2:
                        HashMap map = chatBotScreenFragment.c1;
                        int i12 = ChatBotScreenFragment.g1;
                        if (((Boolean) obj).booleanValue()) {
                            RecyclerView recyclerView = ((i) chatBotScreenFragment.t1()).E;
                            recyclerView.getClass();
                            chatBotScreenFragment.E1(recyclerView, 1);
                            RecyclerView recyclerView2 = ((i) chatBotScreenFragment.t1()).F;
                            recyclerView2.getClass();
                            chatBotScreenFragment.E1(recyclerView2, -1);
                        } else {
                            map.forEach(new in.swiggy.android.discovery.viewmodels.k(i7, new c(chatBotScreenFragment, 2)));
                            map.clear();
                        }
                        return Unit.f87273a;
                    default:
                        List list = (List) obj;
                        int i13 = ChatBotScreenFragment.g1;
                        RecyclerView recyclerView3 = ((i) chatBotScreenFragment.t1()).E;
                        recyclerView3.getClass();
                        chatBotScreenFragment.C1(recyclerView3, list == null ? EmptyList.f87280a : list, false, 1);
                        RecyclerView recyclerView4 = ((i) chatBotScreenFragment.t1()).F;
                        recyclerView4.getClass();
                        if (list == null) {
                            list = EmptyList.f87280a;
                        }
                        chatBotScreenFragment.C1(recyclerView4, list, true, -1);
                        return Unit.f87273a;
                }
            }
        }));
    }
}
