package in.swiggy.android.dagger;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonsui.ui.view.fullscreenvideo.FullScreenVideoActivityV2;
import in.swiggy.android.dash.expandedImage.ExpandedImageFragment;
import in.swiggy.android.dash.itemdetail.ItemDetailFragment;
import in.swiggy.android.dash.photosdetailbottomsheet.PhotosDetailFragment;
import in.swiggy.android.dinersone.dineoutHalfCard.DineoutHalfCardDialogFragment;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.docamerapaybill.activities.PayBillDineoutActivity;
import in.swiggy.android.dogallery.ui.DineoutGalleryActivity;
import in.swiggy.android.dogallery.ui.DineoutMenuFragment;
import in.swiggy.android.feature.fullscreenvideo.FullScreenVideoFragment;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.ExclusivityCommsBottomSheetFragment;
import in.swiggy.android.menupage.subpages.fasteroutletnudge.fragment.MenuFasterOutletNudgeFragment;
import in.swiggy.android.tejas.feature.timeline.model.ItemInfo;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39571a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f39572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f39573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f39575f;

    public f0(w1 w1Var, int i2) {
        this.f39571a = i2;
        int i3 = 3;
        int i4 = 2;
        int i5 = 0;
        int i6 = 1;
        this.b = w1Var;
        switch (i2) {
            case 28:
                this.f39572c = new q4(w1Var, this, i6, i6);
                this.f39573d = new q4(w1Var, this, i4, i6);
                this.f39574e = new q4(w1Var, this, i5, i6);
                this.f39575f = dagger.internal.b.b(new q4(w1Var, this, i3, i6));
                break;
            default:
                int i7 = 27;
                this.f39572c = new k(w1Var, this, i6, i7);
                this.f39573d = new k(w1Var, this, i4, i7);
                this.f39574e = new k(w1Var, this, i5, i7);
                this.f39575f = dagger.internal.b.b(new k(w1Var, this, i3, i7));
                break;
        }
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f39571a;
        Object obj2 = this.f39572c;
        dagger.internal.e eVar = this.f39574e;
        Object obj3 = this.f39573d;
        w1 w1Var = this.b;
        dagger.internal.e eVar2 = this.f39575f;
        switch (i2) {
            case 0:
                MenuComboPdpFragment menuComboPdpFragment = (MenuComboPdpFragment) obj;
                menuComboPdpFragment.x1 = (dagger.android.c) ((g1) obj2).K.get();
                menuComboPdpFragment.A1 = (defpackage.y) eVar2;
                break;
            case 1:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment.x1 = (dagger.android.c) ((g1) obj2).K.get();
                voiceSearchHalfCardFragment.A1 = (k) eVar2;
                voiceSearchHalfCardFragment.g2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                voiceSearchHalfCardFragment.h2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                voiceSearchHalfCardFragment.i2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                break;
            case 2:
                DineoutHalfCardDialogFragment dineoutHalfCardDialogFragment = (DineoutHalfCardDialogFragment) obj;
                dineoutHalfCardDialogFragment.x1 = (dagger.android.c) ((k) ((a0) obj3).f39301e).get();
                dineoutHalfCardDialogFragment.A1 = (k) eVar;
                dineoutHalfCardDialogFragment.Z1 = (in.swiggy.android.discovery.services.a) eVar2.get();
                dineoutHalfCardDialogFragment.d2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            case 3:
                DineoutHalfCardDialogFragment dineoutHalfCardDialogFragment2 = (DineoutHalfCardDialogFragment) obj;
                dineoutHalfCardDialogFragment2.x1 = (dagger.android.c) ((a2) ((n) obj3).p).get();
                dineoutHalfCardDialogFragment2.A1 = (k) eVar;
                dineoutHalfCardDialogFragment2.Z1 = (in.swiggy.android.discovery.services.a) eVar2.get();
                dineoutHalfCardDialogFragment2.d2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            case 4:
                ((DineoutGalleryActivity) obj).f27359i = (dagger.android.c) ((k) eVar).get();
                break;
            case 5:
                DineoutMenuFragment dineoutMenuFragment = (DineoutMenuFragment) obj;
                dineoutMenuFragment.O = (dagger.android.c) ((k) ((a0) obj2).f39301e).get();
                dineoutMenuFragment.Q = (a2) eVar2;
                dineoutMenuFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                dineoutMenuFragment.Y = dagger.internal.b.a(w1Var.E2);
                break;
            case 6:
                DineoutHalfCardDialogFragment dineoutHalfCardDialogFragment3 = (DineoutHalfCardDialogFragment) obj;
                dineoutHalfCardDialogFragment3.x1 = (dagger.android.c) ((a2) ((l2) obj3).f39879m).get();
                dineoutHalfCardDialogFragment3.A1 = (a2) eVar;
                dineoutHalfCardDialogFragment3.Z1 = (in.swiggy.android.discovery.services.a) eVar2.get();
                dineoutHalfCardDialogFragment3.d2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            case 7:
                ExpandedImageFragment expandedImageFragment = (ExpandedImageFragment) obj;
                expandedImageFragment.N = (dagger.android.c) ((y1) obj3).p.get();
                expandedImageFragment.P = new in.swiggy.android.dash.expandedImage.a((String) eVar.get(), (String) eVar2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new com.google.android.exoplayer2.text.cea.i((ExpandedImageFragment) obj2));
                break;
            case 8:
                FullScreenVideoFragment fullScreenVideoFragment = (FullScreenVideoFragment) obj;
                fullScreenVideoFragment.O = (dagger.android.c) ((a2) ((c1) obj3).f39381d).get();
                fullScreenVideoFragment.Q = (a2) eVar2;
                fullScreenVideoFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                fullScreenVideoFragment.Y = dagger.internal.b.a(w1Var.E2);
                fullScreenVideoFragment.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                break;
            case 9:
                FullScreenVideoFragment fullScreenVideoFragment2 = (FullScreenVideoFragment) obj;
                fullScreenVideoFragment2.O = (dagger.android.c) ((a2) ((c1) obj3).f39381d).get();
                fullScreenVideoFragment2.Q = (a2) eVar2;
                fullScreenVideoFragment2.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                fullScreenVideoFragment2.Y = dagger.internal.b.a(w1Var.E2);
                fullScreenVideoFragment2.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                break;
            case 10:
                FullScreenVideoActivityV2 fullScreenVideoActivityV2 = (FullScreenVideoActivityV2) obj;
                fullScreenVideoActivityV2.f27359i = (dagger.android.c) w1Var.o5.get();
                fullScreenVideoActivityV2.f57505k = (p) eVar2;
                fullScreenVideoActivityV2.q = (in.swiggy.android.commonsui.ui.arch.navigation.a) ((dagger.internal.e) obj3).get();
                fullScreenVideoActivityV2.r = dagger.internal.b.a(w1Var.f40463h);
                fullScreenVideoActivityV2.s = dagger.internal.b.a(w1Var.E2);
                fullScreenVideoActivityV2.t = dagger.internal.b.a(w1Var.t);
                break;
            case 11:
                MenuComboPdpFragment menuComboPdpFragment2 = (MenuComboPdpFragment) obj;
                menuComboPdpFragment2.x1 = (dagger.android.c) ((m3) obj2).C0.get();
                menuComboPdpFragment2.A1 = (k2) eVar2;
                break;
            case 12:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment2 = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment2.x1 = (dagger.android.c) ((m3) obj3).C0.get();
                voiceSearchHalfCardFragment2.A1 = (a2) eVar2;
                voiceSearchHalfCardFragment2.g2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                voiceSearchHalfCardFragment2.h2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                voiceSearchHalfCardFragment2.i2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                break;
            case 13:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment3 = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment3.x1 = (dagger.android.c) ((v3) ((z3) obj3).K).get();
                voiceSearchHalfCardFragment3.A1 = (a2) eVar2;
                voiceSearchHalfCardFragment3.g2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                voiceSearchHalfCardFragment3.h2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                voiceSearchHalfCardFragment3.i2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                break;
            case 14:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.x1 = (dagger.android.c) ((l6) obj3).n.get();
                menuItemDetailsBottomSheetV4Fragment.A1 = (a2) eVar;
                menuItemDetailsBottomSheetV4Fragment.Z1 = new in.swiggy.android.widgetitem.dishfirst.kit.c();
                menuItemDetailsBottomSheetV4Fragment.a2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                menuItemDetailsBottomSheetV4Fragment.h2 = (in.swiggy.android.menupage.menuclickservice.a) eVar2.get();
                break;
            case 15:
                MenuComboPdpFragment menuComboPdpFragment3 = (MenuComboPdpFragment) obj;
                menuComboPdpFragment3.x1 = (dagger.android.c) ((l6) obj2).n.get();
                menuComboPdpFragment3.A1 = (k2) eVar2;
                break;
            case 16:
                MenuComboPdpFragment menuComboPdpFragment4 = (MenuComboPdpFragment) obj;
                menuComboPdpFragment4.x1 = (dagger.android.c) ((x5) obj2).f40573i.get();
                menuComboPdpFragment4.A1 = (k2) eVar2;
                break;
            case 17:
                ItemDetailFragment itemDetailFragment = (ItemDetailFragment) obj;
                itemDetailFragment.N = (dagger.android.c) ((y1) obj3).p.get();
                itemDetailFragment.T = new in.swiggy.android.dash.itemdetail.a((ArrayList) eVar.get(), (ItemInfo) eVar2.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                break;
            case 18:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment4 = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment4.x1 = (dagger.android.c) ((v3) ((y3) obj3).p).get();
                voiceSearchHalfCardFragment4.A1 = (v3) eVar2;
                voiceSearchHalfCardFragment4.g2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                voiceSearchHalfCardFragment4.h2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                voiceSearchHalfCardFragment4.i2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment5 = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment5.x1 = (dagger.android.c) ((v3) ((y3) obj3).p).get();
                voiceSearchHalfCardFragment5.A1 = (v3) eVar2;
                voiceSearchHalfCardFragment5.g2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                voiceSearchHalfCardFragment5.h2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                voiceSearchHalfCardFragment5.i2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                break;
            case 20:
                MenuComboPdpFragment menuComboPdpFragment5 = (MenuComboPdpFragment) obj;
                menuComboPdpFragment5.x1 = (dagger.android.c) ((u2) obj2).q.get();
                menuComboPdpFragment5.A1 = (k2) eVar2;
                break;
            case 21:
                ExclusivityCommsBottomSheetFragment exclusivityCommsBottomSheetFragment = (ExclusivityCommsBottomSheetFragment) obj;
                exclusivityCommsBottomSheetFragment.x1 = (dagger.android.c) ((v2) obj3).R.get();
                exclusivityCommsBottomSheetFragment.A1 = (p) eVar2;
                break;
            case 22:
                MenuComboPdpFragment menuComboPdpFragment6 = (MenuComboPdpFragment) obj;
                menuComboPdpFragment6.x1 = (dagger.android.c) ((v2) obj2).R.get();
                menuComboPdpFragment6.A1 = (g4) eVar2;
                break;
            case 23:
                MenuFasterOutletNudgeFragment menuFasterOutletNudgeFragment = (MenuFasterOutletNudgeFragment) obj;
                menuFasterOutletNudgeFragment.x1 = (dagger.android.c) ((v2) obj3).R.get();
                menuFasterOutletNudgeFragment.A1 = (v3) eVar;
                menuFasterOutletNudgeFragment.b2 = (in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a) eVar2.get();
                break;
            case 24:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment6 = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment6.x1 = (dagger.android.c) ((v2) obj3).R.get();
                voiceSearchHalfCardFragment6.A1 = (v3) eVar2;
                voiceSearchHalfCardFragment6.g2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                voiceSearchHalfCardFragment6.h2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                voiceSearchHalfCardFragment6.i2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                break;
            case 25:
                MenuFasterOutletNudgeFragment menuFasterOutletNudgeFragment2 = (MenuFasterOutletNudgeFragment) obj;
                menuFasterOutletNudgeFragment2.x1 = (dagger.android.c) ((l4) obj3).o.get();
                menuFasterOutletNudgeFragment2.A1 = (v3) eVar;
                menuFasterOutletNudgeFragment2.b2 = (in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a) eVar2.get();
                break;
            case 26:
                ExclusivityCommsBottomSheetFragment exclusivityCommsBottomSheetFragment2 = (ExclusivityCommsBottomSheetFragment) obj;
                exclusivityCommsBottomSheetFragment2.x1 = (dagger.android.c) ((n4) obj3).o.get();
                exclusivityCommsBottomSheetFragment2.A1 = (p) eVar2;
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment7 = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment7.x1 = (dagger.android.c) ((n4) obj3).o.get();
                voiceSearchHalfCardFragment7.A1 = (v3) eVar2;
                voiceSearchHalfCardFragment7.g2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                voiceSearchHalfCardFragment7.h2 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                voiceSearchHalfCardFragment7.i2 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                break;
            case 28:
                PayBillDineoutActivity payBillDineoutActivity = (PayBillDineoutActivity) obj;
                payBillDineoutActivity.f27359i = (dagger.android.c) ((q4) eVar).get();
                payBillDineoutActivity.f45374l = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                break;
            default:
                PhotosDetailFragment photosDetailFragment = (PhotosDetailFragment) obj;
                photosDetailFragment.N = (dagger.android.c) ((y1) obj3).p.get();
                photosDetailFragment.T = new in.swiggy.android.dash.photosdetailbottomsheet.b((List) eVar.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.dash.photosdetailbottomsheet.a) eVar2.get());
                break;
        }
    }

    public f0(w1 w1Var, n nVar, DineoutHalfCardDialogFragment dineoutHalfCardDialogFragment) {
        this.f39571a = 3;
        this.b = w1Var;
        this.f39573d = nVar;
        this.f39572c = dineoutHalfCardDialogFragment;
        int i2 = 21;
        this.f39574e = new k(w1Var, this, 0, i2);
        this.f39575f = dagger.internal.b.b(new k(w1Var, this, 1, i2));
    }

    public f0(w1 w1Var, a0 a0Var) {
        this.f39571a = 5;
        this.b = w1Var;
        this.f39572c = a0Var;
        this.f39573d = dagger.internal.f.a(new a2(w1Var, this, 1, 0));
        this.f39574e = dagger.internal.f.a(new a2(w1Var, this, 2, 0));
        this.f39575f = new a2(w1Var, this, 0, 0);
    }

    public f0(w1 w1Var, a0 a0Var, DineoutHalfCardDialogFragment dineoutHalfCardDialogFragment) {
        this.f39571a = 2;
        this.b = w1Var;
        this.f39573d = a0Var;
        this.f39572c = dineoutHalfCardDialogFragment;
        int i2 = 18;
        this.f39574e = new k(w1Var, this, 0, i2);
        this.f39575f = dagger.internal.b.b(new k(w1Var, this, 1, i2));
    }

    public f0(w1 w1Var, g1 g1Var) {
        this.f39571a = 0;
        this.b = w1Var;
        this.f39572c = g1Var;
        this.f39573d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39574e = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(g1Var.e1, g1Var.T, w1Var.s, 2));
        this.f39575f = new defpackage.y(this, 6);
    }

    public f0(w1 w1Var, g1 g1Var, VoiceSearchHalfCardFragment voiceSearchHalfCardFragment) {
        this.f39571a = 1;
        this.b = w1Var;
        this.f39572c = g1Var;
        this.f39573d = voiceSearchHalfCardFragment;
        int i2 = 8;
        this.f39574e = dagger.internal.b.b(new k(w1Var, this, 1, i2));
        this.f39575f = new k(w1Var, this, 0, i2);
    }

    public f0(w1 w1Var, j1 j1Var, u2 u2Var) {
        this.f39571a = 20;
        this.b = w1Var;
        this.f39572c = u2Var;
        this.f39573d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39574e = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(u2Var.s, u2Var.f40374m, w1Var.s, 2));
        this.f39575f = new k2(this, 24);
    }

    public f0(w1 w1Var, j1 j1Var, v2 v2Var) {
        this.f39571a = 22;
        this.b = w1Var;
        this.f39572c = v2Var;
        this.f39573d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39574e = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(v2Var.T, v2Var.f40423l, w1Var.s, 2));
        this.f39575f = new g4(this, 1);
    }

    public f0(w1 w1Var, j1 j1Var, v2 v2Var, VoiceSearchHalfCardFragment voiceSearchHalfCardFragment) {
        this.f39571a = 24;
        this.b = w1Var;
        this.f39573d = v2Var;
        this.f39572c = voiceSearchHalfCardFragment;
        this.f39574e = dagger.internal.b.b(new v3(w1Var, this, 1, 18));
        this.f39575f = new v3(w1Var, this, 0, 18);
    }

    public f0(w1 w1Var, j1 j1Var, v2 v2Var, ExclusivityCommsBottomSheetFragment exclusivityCommsBottomSheetFragment) {
        this.f39571a = 21;
        this.b = w1Var;
        this.f39573d = v2Var;
        this.f39572c = exclusivityCommsBottomSheetFragment;
        int i2 = 7;
        this.f39574e = dagger.internal.b.b(new p(this, 1, i2));
        this.f39575f = new p(this, 0, i2);
    }

    public f0(w1 w1Var, j1 j1Var, v2 v2Var, MenuFasterOutletNudgeFragment menuFasterOutletNudgeFragment) {
        this.f39571a = 23;
        this.b = w1Var;
        this.f39573d = v2Var;
        this.f39572c = menuFasterOutletNudgeFragment;
        this.f39574e = new v3(w1Var, this, 0, 16);
        this.f39575f = dagger.internal.b.b(new v3(w1Var, this, 1, 16));
    }

    public f0(w1 w1Var, l2 l2Var, DineoutHalfCardDialogFragment dineoutHalfCardDialogFragment) {
        this.f39571a = 6;
        this.b = w1Var;
        this.f39573d = l2Var;
        this.f39572c = dineoutHalfCardDialogFragment;
        this.f39574e = new a2(w1Var, this, 0, 5);
        this.f39575f = dagger.internal.b.b(new a2(w1Var, this, 1, 5));
    }

    public f0(w1 w1Var, y3 y3Var, VoiceSearchHalfCardFragment voiceSearchHalfCardFragment) {
        this.f39571a = 18;
        this.b = w1Var;
        this.f39573d = y3Var;
        this.f39572c = voiceSearchHalfCardFragment;
        this.f39574e = dagger.internal.b.b(new v3(w1Var, this, 1, 6));
        this.f39575f = new v3(w1Var, this, 0, 6);
    }

    public f0(w1 w1Var, y3 y3Var, VoiceSearchHalfCardFragment voiceSearchHalfCardFragment, byte b) {
        this.f39571a = 19;
        this.b = w1Var;
        this.f39573d = y3Var;
        this.f39572c = voiceSearchHalfCardFragment;
        this.f39574e = dagger.internal.b.b(new v3(w1Var, this, 1, 7));
        this.f39575f = new v3(w1Var, this, 0, 7);
    }

    public f0(w1 w1Var, z3 z3Var, VoiceSearchHalfCardFragment voiceSearchHalfCardFragment) {
        this.f39571a = 13;
        this.b = w1Var;
        this.f39573d = z3Var;
        this.f39572c = voiceSearchHalfCardFragment;
        this.f39574e = dagger.internal.b.b(new a2(w1Var, this, 1, 25));
        this.f39575f = new a2(w1Var, this, 0, 25);
    }

    public f0(w1 w1Var, n4 n4Var, l4 l4Var, MenuFasterOutletNudgeFragment menuFasterOutletNudgeFragment) {
        this.f39571a = 25;
        this.b = w1Var;
        this.f39573d = l4Var;
        this.f39572c = menuFasterOutletNudgeFragment;
        this.f39574e = new v3(w1Var, this, 0, 20);
        this.f39575f = dagger.internal.b.b(new v3(w1Var, this, 1, 20));
    }

    public f0(w1 w1Var, n4 n4Var, VoiceSearchHalfCardFragment voiceSearchHalfCardFragment) {
        this.f39571a = 27;
        this.b = w1Var;
        this.f39573d = n4Var;
        this.f39572c = voiceSearchHalfCardFragment;
        this.f39574e = dagger.internal.b.b(new v3(w1Var, this, 1, 24));
        this.f39575f = new v3(w1Var, this, 0, 24);
    }

    public f0(w1 w1Var, n4 n4Var, ExclusivityCommsBottomSheetFragment exclusivityCommsBottomSheetFragment) {
        this.f39571a = 26;
        this.b = w1Var;
        this.f39573d = n4Var;
        this.f39572c = exclusivityCommsBottomSheetFragment;
        int i2 = 8;
        this.f39574e = dagger.internal.b.b(new p(this, 1, i2));
        this.f39575f = new p(this, 0, i2);
    }

    public f0(w1 w1Var, FullScreenVideoActivityV2 fullScreenVideoActivityV2) {
        this.f39571a = 10;
        this.b = w1Var;
        this.f39572c = fullScreenVideoActivityV2;
        int i2 = 5;
        this.f39573d = dagger.internal.b.b(new p(this, 1, i2));
        this.f39574e = dagger.internal.b.b(new p(this, 2, i2));
        this.f39575f = new p(this, 0, i2);
    }

    public f0(w1 w1Var, x5 x5Var) {
        this.f39571a = 16;
        this.b = w1Var;
        this.f39572c = x5Var;
        this.f39573d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39574e = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(x5Var.H2, x5Var.u2, w1Var.s, 2));
        this.f39575f = new k2(this, 16);
    }

    public f0(w1 w1Var, m3 m3Var) {
        this.f39571a = 11;
        this.b = w1Var;
        this.f39572c = m3Var;
        this.f39573d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39574e = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(m3Var.y2, m3Var.w2, w1Var.s, 2));
        this.f39575f = new k2(this, 6);
    }

    public f0(w1 w1Var, m3 m3Var, VoiceSearchHalfCardFragment voiceSearchHalfCardFragment) {
        this.f39571a = 12;
        this.b = w1Var;
        this.f39573d = m3Var;
        this.f39572c = voiceSearchHalfCardFragment;
        this.f39574e = dagger.internal.b.b(new a2(w1Var, this, 1, 21));
        this.f39575f = new a2(w1Var, this, 0, 21);
    }

    public f0(w1 w1Var, l6 l6Var, MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment) {
        this.f39571a = 14;
        this.b = w1Var;
        this.f39573d = l6Var;
        this.f39572c = menuItemDetailsBottomSheetV4Fragment;
        this.f39574e = new a2(w1Var, this, 0, 26);
        this.f39575f = dagger.internal.b.b(new a2(w1Var, this, 1, 26));
    }

    public f0(w1 w1Var, l6 l6Var) {
        this.f39571a = 15;
        this.b = w1Var;
        this.f39572c = l6Var;
        this.f39573d = in.swiggy.android.compose.screen.host.o6.m(w1Var.s, w1Var.f40463h, w1Var.r, w1Var.f40467l);
        this.f39574e = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(l6Var.P, l6Var.N, w1Var.s, 2));
        this.f39575f = new k2(this, 15);
    }

    public f0(w1 w1Var, y1 y1Var, ItemDetailFragment itemDetailFragment) {
        this.f39571a = 17;
        this.b = w1Var;
        this.f39573d = y1Var;
        this.f39572c = itemDetailFragment;
        int i2 = 6;
        this.f39574e = dagger.internal.b.b(new p(this, 0, i2));
        this.f39575f = dagger.internal.b.b(new p(this, 1, i2));
    }

    public f0(w1 w1Var, y1 y1Var, ExpandedImageFragment expandedImageFragment) {
        this.f39571a = 7;
        this.b = w1Var;
        this.f39573d = y1Var;
        this.f39572c = expandedImageFragment;
        int i2 = 4;
        this.f39574e = dagger.internal.b.b(new p(this, 0, i2));
        this.f39575f = dagger.internal.b.b(new p(this, 1, i2));
    }

    public f0(w1 w1Var, y1 y1Var, PhotosDetailFragment photosDetailFragment) {
        this.f39571a = 29;
        this.b = w1Var;
        this.f39573d = y1Var;
        this.f39572c = photosDetailFragment;
        int i2 = 9;
        this.f39574e = dagger.internal.b.b(new p(this, 0, i2));
        this.f39575f = dagger.internal.b.b(new p(this, 1, i2));
    }

    public f0(w1 w1Var, c1 c1Var, FullScreenVideoFragment fullScreenVideoFragment, byte b) {
        this.f39571a = 9;
        this.b = w1Var;
        this.f39573d = c1Var;
        this.f39572c = fullScreenVideoFragment;
        this.f39574e = dagger.internal.b.b(new a2(w1Var, this, 1, 10));
        this.f39575f = new a2(w1Var, this, 0, 10);
    }

    public f0(w1 w1Var, c1 c1Var, FullScreenVideoFragment fullScreenVideoFragment) {
        this.f39571a = 8;
        this.b = w1Var;
        this.f39573d = c1Var;
        this.f39572c = fullScreenVideoFragment;
        this.f39574e = dagger.internal.b.b(new a2(w1Var, this, 1, 9));
        this.f39575f = new a2(w1Var, this, 0, 9);
    }
}
