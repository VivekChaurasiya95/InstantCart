package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.fragment.app.FragmentActivity;
import com.google.android.exoplayer2.o1;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.threedsui.view.activities.FallbackActivity;
import in.swiggy.android.commonsui.swipeslider.SwipeSliderView;
import in.swiggy.android.commonsui.ui.fragment.BottomsheetFragment;
import in.swiggy.android.commonsui.ui.view.FakeBottomSheet;
import in.swiggy.android.commonsui.ui.view.quickfilter.QuickFilterChip;
import in.swiggy.android.dash.orderdetails.refund.RefundCustomDialogFragment;
import in.swiggy.android.dash.view.GenericTooltipLayout;
import in.swiggy.android.dash.view.dialogs.SingleActionDialog;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListFragment;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.views.EventsDropDownFilter;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import in.swiggy.android.dls.filterchip.dropdown.DropdownChip;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.docamerapaybill.fragments.CameraFragment;
import in.swiggy.android.docamerapaybill.fragments.PayBillDineoutFragment;
import in.swiggy.android.dochatbot.ui.ChatBotScreenFragment;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19380a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b0(Object obj, int i2) {
        this.f19380a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:88:0x017e  */
    /* JADX WARN: Code duplicated, block: B:92:0x018e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0199  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b1  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object next;
        String str;
        Object next2;
        String str2;
        androidx.activity.i0 onBackPressedDispatcher;
        char c2;
        String str3;
        Object next3;
        in.swiggy.android.dls.filterchip.dropdown.j jVar;
        String str4;
        Iterator it;
        in.swiggy.android.dls.filterchip.dropdown.e eVar;
        String str5;
        int length;
        Object next4;
        int length2;
        String clickObjectName;
        androidx.activity.i0 onBackPressedDispatcher2;
        androidx.activity.i0 onBackPressedDispatcher3;
        int i2 = this.f19380a;
        String str6 = "";
        char c3 = 2;
        Object next5 = null;
        char c4 = 1;
        int i3 = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                o0 o0Var = ((c0) obj).f19389g;
                o1 o1Var = o0Var.K;
                if (o1Var == null) {
                    return;
                }
                com.google.android.exoplayer2.trackselection.w wVarC = o1Var.C();
                HashMap map = new HashMap(wVarC.x.f19289a);
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    if (com.google.android.exoplayer2.util.m.h(((com.google.android.exoplayer2.trackselection.t) it2.next()).f19288a.f18630c[0].f18089l) == 1) {
                        it2.remove();
                    }
                }
                com.google.android.exoplayer2.trackselection.u uVar = new com.google.android.exoplayer2.trackselection.u(map);
                HashSet hashSet = new HashSet(wVarC.y);
                hashSet.remove(1);
                o1 o1Var2 = o0Var.K;
                int i4 = com.google.android.exoplayer2.util.x.f19759a;
                o1Var2.Y(wVarC.a().e(uVar).c(hashSet).a());
                o0Var.C0.f19424e[1] = o0Var.getResources().getString(u.exo_track_selection_auto);
                o0Var.e1.dismiss();
                return;
            case 1:
                i0 i0Var = (i0) obj;
                o0 o0Var2 = i0Var.x;
                int iP = i0Var.p();
                if (iP == 0) {
                    o0Var2.c(o0Var2.c1);
                    return;
                } else if (iP == 1) {
                    o0Var2.c(o0Var2.y1);
                    return;
                } else {
                    o0Var2.e1.dismiss();
                    return;
                }
            case 2:
                o0 o0Var3 = ((c0) obj).f19389g;
                o1 o1Var3 = o0Var3.K;
                if (o1Var3 != null) {
                    com.google.android.exoplayer2.trackselection.w wVarC2 = o1Var3.C();
                    o1 o1Var4 = o0Var3.K;
                    com.google.android.exoplayer2.trackselection.v vVarA = wVarC2.a();
                    com.google.common.collect.r0 r0Var = new com.google.common.collect.r0();
                    r0Var.c(wVarC2.y);
                    r0Var.b(3);
                    o1Var4.Y(vVarA.c(r0Var.J()).a());
                    o0Var3.e1.dismiss();
                    return;
                }
                return;
            case 3:
                t0 t0Var = (t0) obj;
                t0Var.g();
                if (view.getId() == q.exo_overflow_show) {
                    t0Var.q.start();
                    return;
                } else {
                    if (view.getId() == q.exo_overflow_hide) {
                        t0Var.r.start();
                        return;
                    }
                    return;
                }
            case 4:
                int i5 = FallbackActivity.r;
                ((FallbackActivity) obj).C0();
                return;
            case 5:
                in.swiggy.android.blpathways.tutorial.g.b((in.swiggy.android.blpathways.tutorial.g) obj);
                return;
            case 6:
                ((in.swiggy.android.commons.extension.a) obj).invoke(view);
                return;
            case 7:
                SwipeSliderView swipeSliderView = (SwipeSliderView) obj;
                int i6 = SwipeSliderView.F;
                in.swiggy.android.commonsui.swipeslider.b bVar = swipeSliderView.y;
                if (bVar != null) {
                    bVar.b(swipeSliderView.d());
                }
                Function0 function0 = swipeSliderView.q;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 8:
                ((BottomsheetFragment) obj).onBackPress();
                return;
            case 9:
                Function0 function1 = ((FakeBottomSheet) obj).f32461h;
                if (function1 != null) {
                    function1.invoke();
                    return;
                }
                return;
            case 10:
                boolean z = true;
                QuickFilterChip quickFilterChip = (QuickFilterChip) obj;
                in.swiggy.android.commonsui.ui.view.quickfilter.c cVar = quickFilterChip.f32531c;
                if (cVar != null) {
                    in.swiggy.android.widget.list.expandable.cta.di.a aVar = cVar.b;
                    if (aVar instanceof in.swiggy.android.commonsui.ui.view.quickfilter.j) {
                        ((in.swiggy.android.commonsui.ui.view.quickfilter.j) aVar).f32545d.invoke();
                        return;
                    }
                    if (!(aVar instanceof in.swiggy.android.commonsui.ui.view.quickfilter.i)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    in.swiggy.android.commonsui.ui.view.quickfilter.i iVar = (in.swiggy.android.commonsui.ui.view.quickfilter.i) aVar;
                    iVar.f32544e.b();
                    in.swiggy.android.dls.filterchip.dropdown.g gVar = iVar.f32543d;
                    List list = gVar.f45058c;
                    in.swiggy.android.dls.filterchip.dropdown.i iVar2 = gVar.b;
                    if (quickFilterChip.b.isShowing()) {
                        quickFilterChip.b.dismiss();
                    }
                    int dimensionPixelSize = quickFilterChip.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dropdown_window_min_text_width);
                    int dimensionPixelSize2 = quickFilterChip.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dropdown_window_max_text_width);
                    int dimensionPixelSize3 = quickFilterChip.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dropdown_window_text_outer_space);
                    Iterator it3 = iVar2.f45060a.iterator();
                    if (it3.hasNext()) {
                        next = it3.next();
                        if (it3.hasNext()) {
                            int length3 = ((in.swiggy.android.dls.filterchip.dropdown.j) next).f45061a.length();
                            while (true) {
                                Object next6 = it3.next();
                                char c5 = c3;
                                int length4 = ((in.swiggy.android.dls.filterchip.dropdown.j) next6).f45061a.length();
                                if (length3 < length4) {
                                    length3 = length4;
                                    next = next6;
                                }
                                if (it3.hasNext()) {
                                    c3 = c5;
                                    z = true;
                                }
                            }
                        }
                    } else {
                        next = null;
                    }
                    in.swiggy.android.dls.filterchip.dropdown.j jVar2 = (in.swiggy.android.dls.filterchip.dropdown.j) next;
                    if (jVar2 == null || (str = jVar2.f45061a) == null) {
                        str = "";
                    }
                    Iterator it4 = list.iterator();
                    if (it4.hasNext()) {
                        next2 = it4.next();
                        if (it4.hasNext()) {
                            int length5 = ((in.swiggy.android.dls.filterchip.dropdown.e) next2).f45052a.length();
                            while (true) {
                                Object next7 = it4.next();
                                int length6 = ((in.swiggy.android.dls.filterchip.dropdown.e) next7).f45052a.length();
                                if (length5 < length6) {
                                    length5 = length6;
                                    next2 = next7;
                                }
                                if (it4.hasNext()) {
                                    z = true;
                                }
                            }
                        }
                    } else {
                        next2 = null;
                    }
                    in.swiggy.android.dls.filterchip.dropdown.e eVar2 = (in.swiggy.android.dls.filterchip.dropdown.e) next2;
                    if (eVar2 != null && (str2 = eVar2.f45052a) != null) {
                        str6 = str2;
                    }
                    if (str.length() < str6.length()) {
                        str = str6;
                    }
                    Rect rect = new Rect();
                    quickFilterChip.f32532d.getPaint().getTextBounds(str, 0, str.length(), rect);
                    int iWidth = rect.width();
                    if (iWidth > dimensionPixelSize) {
                        dimensionPixelSize = Math.min(iWidth, dimensionPixelSize2);
                    }
                    Context context = quickFilterChip.getContext();
                    context.getClass();
                    in.swiggy.android.commonsui.ui.view.quickfilter.h hVar = new in.swiggy.android.commonsui.ui.view.quickfilter.h(context, quickFilterChip, dimensionPixelSize + dimensionPixelSize3);
                    quickFilterChip.b = hVar;
                    hVar.setOnDismissListener(new in.swiggy.android.commonsui.ui.view.quickfilter.b(quickFilterChip, i3));
                    in.swiggy.android.commonsui.ui.view.quickfilter.h hVar2 = quickFilterChip.b;
                    hVar2.getClass();
                    Context context2 = hVar2.f32538a;
                    int dimensionPixelSize4 = context2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small) / 2;
                    hVar2.f32540d = gVar;
                    in.swiggy.android.nux.fragments.b.e0(hVar2, quickFilterChip, 0 - dimensionPixelSize4, -(quickFilterChip.getHeight() + dimensionPixelSize4));
                    in.swiggy.android.commonsui.ui.databinding.j jVar3 = hVar2.f32539c;
                    ((RadioGroup) jVar3.f32424g).removeAllViews();
                    ((RadioGroup) jVar3.f32424g).setOnCheckedChangeListener(null);
                    int i7 = 0;
                    for (Object obj2 : iVar2.f45060a) {
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        AppCompatRadioButton appCompatRadioButton = new AppCompatRadioButton(hVar2.f32538a, null, in.swiggy.android.dls.f.dropdownRadioButtonStyle);
                        appCompatRadioButton.setText(((in.swiggy.android.dls.filterchip.dropdown.j) obj2).f45061a);
                        RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-1, -2);
                        layoutParams.setMargins(0, appCompatRadioButton.getContext().getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), 0, 0);
                        appCompatRadioButton.setLayoutParams(layoutParams);
                        appCompatRadioButton.setEnabled(z);
                        appCompatRadioButton.setOnCheckedChangeListener(new in.swiggy.android.commonsui.ui.view.quickfilter.f());
                        ((RadioGroup) jVar3.f32424g).addView(appCompatRadioButton);
                        Integer num = iVar2.b;
                        if (num != null && i7 == num.intValue()) {
                            ((RadioGroup) jVar3.f32424g).check(appCompatRadioButton.getId());
                        }
                        androidx.core.view.x0.o(appCompatRadioButton, new in.swiggy.android.commonsui.bindingadapters.n(1, appCompatRadioButton, hVar2));
                        i7 = i8;
                        z = true;
                    }
                    ((RadioGroup) jVar3.f32424g).setOnCheckedChangeListener(hVar2.f32542f);
                    in.swiggy.android.commonsui.ui.databinding.j jVar4 = hVar2.f32539c;
                    ((View) jVar4.f32422e).setVisibility(!list.isEmpty() ? 0 : 8);
                    hVar2.f32541e.f11495d.b(list, null);
                    jVar4.f32423f.setVisibility(0);
                    ((LinearLayout) jVar4.f32420c).setVisibility(0);
                    ((DlsTextView) jVar4.f32421d).setText(gVar.f45059d);
                    View contentView = hVar2.getContentView();
                    contentView.getClass();
                    contentView.setPadding(contentView.getPaddingLeft(), contentView.getPaddingTop(), contentView.getPaddingRight(), context2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_0));
                    View contentView2 = quickFilterChip.b.getContentView();
                    contentView2.getClass();
                    if (!contentView2.isLaidOut() || contentView2.isLayoutRequested()) {
                        contentView2.addOnLayoutChangeListener(new com.google.android.material.bottomappbar.a(quickFilterChip, 4));
                        return;
                    } else {
                        QuickFilterChip.l(quickFilterChip, quickFilterChip, contentView2.getWidth() - quickFilterChip.getContext().getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small));
                        return;
                    }
                }
                return;
            case 11:
                ((in.swiggy.android.commonsui.ui.view.quickfilter.h) obj).a();
                return;
            case 12:
                ((Function0) ((Map.Entry) obj).getValue()).invoke();
                return;
            case 13:
                ((RefundCustomDialogFragment) obj).dismissAllowingStateLoss();
                return;
            case 14:
                ((GenericTooltipLayout) obj).f41367i.invoke();
                return;
            case 15:
                SingleActionDialog singleActionDialog = (SingleActionDialog) obj;
                Function0 function2 = singleActionDialog.R;
                if (function2 != null) {
                    function2.invoke();
                }
                singleActionDialog.dismiss();
                return;
            case 16:
                int i9 = BookingCardListFragment.A0;
                FragmentActivity activity = ((BookingCardListFragment) obj).getActivity();
                if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                    return;
                }
                onBackPressedDispatcher.c();
                return;
            case 17:
                ((DiscoveryFragment) obj).requireActivity().onBackPressed();
                return;
            case 18:
                EventsDropDownFilter.l((EventsDropDownFilter) obj);
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                DropdownChip dropdownChip = (DropdownChip) obj;
                in.swiggy.android.dls.filterchip.dropdown.k kVar = dropdownChip.f45040c;
                if (kVar == null) {
                    return;
                }
                com.facebook.appevents.codeless.i iVar3 = kVar.f45062a;
                kVar.f45063c.b();
                if (kVar.b.b) {
                    in.swiggy.android.dls.filterchip.dropdown.q qVar = dropdownChip.b;
                    if (qVar != null && qVar.isShowing()) {
                        qVar.dismiss();
                        dropdownChip.b = null;
                    }
                    int dimensionPixelSize5 = dropdownChip.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dropdown_window_min_text_width);
                    int dimensionPixelSize6 = dropdownChip.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dropdown_window_max_text_width);
                    int dimensionPixelSize7 = dropdownChip.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dropdown_window_text_outer_space);
                    if (iVar3 instanceof in.swiggy.android.dls.filterchip.dropdown.g) {
                        in.swiggy.android.dls.filterchip.dropdown.g gVar2 = (in.swiggy.android.dls.filterchip.dropdown.g) iVar3;
                        Iterator it5 = gVar2.b.f45060a.iterator();
                        if (it5.hasNext()) {
                            next3 = it5.next();
                            if (it5.hasNext()) {
                                int length7 = ((in.swiggy.android.dls.filterchip.dropdown.j) next3).f45061a.length();
                                while (true) {
                                    Object next8 = it5.next();
                                    c2 = c4;
                                    int length8 = ((in.swiggy.android.dls.filterchip.dropdown.j) next8).f45061a.length();
                                    if (length7 < length8) {
                                        length7 = length8;
                                        next3 = next8;
                                    }
                                    if (it5.hasNext()) {
                                        c4 = c2;
                                    }
                                }
                            }
                            jVar = (in.swiggy.android.dls.filterchip.dropdown.j) next3;
                            if (jVar != null || (str4 = jVar.f45061a) == null) {
                                str4 = "";
                            }
                            it = gVar2.f45058c.iterator();
                            if (it.hasNext()) {
                                next5 = it.next();
                                if (it.hasNext()) {
                                    length = ((in.swiggy.android.dls.filterchip.dropdown.e) next5).f45052a.length();
                                    do {
                                        next4 = it.next();
                                        length2 = ((in.swiggy.android.dls.filterchip.dropdown.e) next4).f45052a.length();
                                        if (length < length2) {
                                            next5 = next4;
                                            length = length2;
                                        }
                                    } while (it.hasNext());
                                }
                            }
                            eVar = (in.swiggy.android.dls.filterchip.dropdown.e) next5;
                            if (eVar != null && (str5 = eVar.f45052a) != null) {
                                str6 = str5;
                            }
                            if (str4.length() >= str6.length()) {
                                str6 = str4;
                            }
                        } else {
                            next3 = null;
                        }
                        c2 = 1;
                        jVar = (in.swiggy.android.dls.filterchip.dropdown.j) next3;
                        if (jVar != null) {
                            str4 = "";
                        } else {
                            str4 = "";
                        }
                        it = gVar2.f45058c.iterator();
                        if (it.hasNext()) {
                            next5 = it.next();
                            if (it.hasNext()) {
                                length = ((in.swiggy.android.dls.filterchip.dropdown.e) next5).f45052a.length();
                                do {
                                    next4 = it.next();
                                    length2 = ((in.swiggy.android.dls.filterchip.dropdown.e) next4).f45052a.length();
                                    if (length < length2) {
                                        next5 = next4;
                                        length = length2;
                                    }
                                } while (it.hasNext());
                            }
                        }
                        eVar = (in.swiggy.android.dls.filterchip.dropdown.e) next5;
                        if (eVar != null) {
                            str6 = str5;
                        }
                        if (str4.length() >= str6.length()) {
                            str6 = str4;
                        }
                    } else {
                        c2 = 1;
                        if (!(iVar3 instanceof in.swiggy.android.dls.filterchip.dropdown.h)) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        Iterator it6 = ((in.swiggy.android.dls.filterchip.dropdown.h) iVar3).b.f45060a.iterator();
                        if (it6.hasNext()) {
                            next5 = it6.next();
                            if (it6.hasNext()) {
                                int length9 = ((in.swiggy.android.dls.filterchip.dropdown.j) next5).f45061a.length();
                                do {
                                    Object next9 = it6.next();
                                    int length10 = ((in.swiggy.android.dls.filterchip.dropdown.j) next9).f45061a.length();
                                    if (length9 < length10) {
                                        next5 = next9;
                                        length9 = length10;
                                    }
                                } while (it6.hasNext());
                            }
                        }
                        in.swiggy.android.dls.filterchip.dropdown.j jVar5 = (in.swiggy.android.dls.filterchip.dropdown.j) next5;
                        if (jVar5 != null && (str3 = jVar5.f45061a) != null) {
                            str6 = str3;
                        }
                    }
                    Rect rect2 = new Rect();
                    dropdownChip.f45046i.getPaint().getTextBounds(str6, 0, str6.length(), rect2);
                    int iWidth2 = rect2.width();
                    if (iWidth2 > dimensionPixelSize5) {
                        dimensionPixelSize5 = Math.min(iWidth2, dimensionPixelSize6);
                    }
                    int i10 = dimensionPixelSize5 + dimensionPixelSize7;
                    Context context3 = dropdownChip.getContext();
                    context3.getClass();
                    FilterUiSize filterUiSize = dropdownChip.f45044g;
                    FilterUiSize filterUiSize2 = FilterUiSize.Compact;
                    in.swiggy.android.dls.filterchip.dropdown.q qVar2 = new in.swiggy.android.dls.filterchip.dropdown.q(context3, dropdownChip, i10, filterUiSize == filterUiSize2 ? 2 : dropdownChip.f45042e, filterUiSize == filterUiSize2 ? c2 : 0);
                    dropdownChip.b = qVar2;
                    qVar2.getContentView().setVisibility(4);
                    int measuredHeight = dropdownChip.f45039a.f44991a.getMeasuredHeight();
                    in.swiggy.android.dataencryption.c cVar2 = dropdownChip.f45047j;
                    iVar3.getClass();
                    cVar2.getClass();
                    int[] iArr = new int[2];
                    dropdownChip.getLocationOnScreen(iArr);
                    qVar2.getContentView().getViewTreeObserver().addOnGlobalLayoutListener(new in.swiggy.android.dls.filterchip.dropdown.p(qVar2, iArr, measuredHeight, dropdownChip, cVar2));
                    qVar2.f45075g = iVar3;
                    qVar2.showAtLocation(dropdownChip, 8388659, qVar2.c(iArr[0]), iArr[c2] - ((Number) qVar2.f45079k.getF87262a()).intValue());
                    qVar2.f(iVar3);
                    View contentView3 = qVar2.getContentView();
                    contentView3.getClass();
                    if (!contentView3.isLaidOut() || contentView3.isLayoutRequested()) {
                        contentView3.addOnLayoutChangeListener(new com.google.android.material.bottomappbar.a(dropdownChip, 5));
                        return;
                    } else {
                        DropdownChip.l(dropdownChip, dropdownChip, contentView3.getWidth() - dropdownChip.getContext().getResources().getDimensionPixelSize(dropdownChip.f45044g == filterUiSize2 ? in.swiggy.android.dls.h.spacing_xx_small : in.swiggy.android.dls.h.spacing_xxx_small));
                        return;
                    }
                }
                return;
            case 20:
                ((in.swiggy.android.dls.filterchip.dropdown.q) obj).d();
                return;
            case 21:
                ((in.swiggy.android.dataencryption.c) obj).invoke();
                return;
            case 22:
                CameraFragment cameraFragment = (CameraFragment) obj;
                int i11 = CameraFragment.g1;
                view.performHapticFeedback(1);
                FragmentActivity activity2 = cameraFragment.getActivity();
                if (activity2 != null && (onBackPressedDispatcher2 = activity2.getOnBackPressedDispatcher()) != null) {
                    onBackPressedDispatcher2.c();
                }
                in.swiggy.android.docamerapaybill.viewmodels.e eVar3 = (in.swiggy.android.docamerapaybill.viewmodels.e) cameraFragment.u1();
                in.swiggy.android.docamerapaybill.viewmodels.j jVar6 = (in.swiggy.android.docamerapaybill.viewmodels.j) eVar3.e4().f45465m.b;
                AnalyticsData analyticsData = jVar6 != null ? jVar6.f45479a.getAnalyticsData() : null;
                in.swiggy.android.analytics.interfaces.a aVarB4 = eVar3.b4();
                String str7 = eVar3.f45446d;
                if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                    clickObjectName = "scan-qr-page";
                }
                eVar3.b4().d(aVarB4.f(0, str7, clickObjectName, "scan-qr-page-close-click", analyticsData != null ? analyticsData.getContext() : null));
                return;
            case 23:
                PayBillDineoutFragment payBillDineoutFragment = (PayBillDineoutFragment) obj;
                int i12 = PayBillDineoutFragment.C0;
                ((in.swiggy.android.docamerapaybill.viewmodels.e) payBillDineoutFragment.u1()).n4();
                payBillDineoutFragment.B1(false);
                FragmentActivity activity3 = payBillDineoutFragment.getActivity();
                if (activity3 == null || (onBackPressedDispatcher3 = activity3.getOnBackPressedDispatcher()) == null) {
                    return;
                }
                onBackPressedDispatcher3.c();
                return;
            case 24:
                int i13 = ChatBotScreenFragment.g1;
                DLSLottieAnimationView dLSLottieAnimationView = ((in.swiggy.android.dochatbot.databinding.i) ((ChatBotScreenFragment) obj).t1()).B;
                if (dLSLottieAnimationView.f13953e.l()) {
                    dLSLottieAnimationView.f();
                }
                dLSLottieAnimationView.j();
                return;
            case 25:
                ((in.swiggy.android.dataencryption.c) obj).invoke();
                return;
            case 26:
                in.swiggy.android.dodineoutwidgets.viewmodels.c cVar3 = (in.swiggy.android.dodineoutwidgets.viewmodels.c) obj;
                if (cVar3 != null) {
                    cVar3.f46706c.invoke(cVar3.f46705a);
                    return;
                }
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.k kVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.k) obj;
                kVar2.f46937d.invoke(kVar2.f46935a);
                return;
            case 28:
                in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t tVar = (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t) obj;
                if (tVar != null) {
                    Function0 function3 = tVar.f47013m;
                    if (function3 != null) {
                        function3.invoke();
                    }
                    tVar.f47004d.invoke(tVar.f47002a);
                    return;
                }
                return;
            default:
                FullWidthButton fullWidthButton = (FullWidthButton) obj;
                if (fullWidthButton != null) {
                    fullWidthButton.performClick();
                    return;
                }
                return;
        }
    }
}
