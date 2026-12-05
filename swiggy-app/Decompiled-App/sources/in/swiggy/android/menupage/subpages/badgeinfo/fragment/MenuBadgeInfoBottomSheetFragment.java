package in.swiggy.android.menupage.subpages.badgeinfo.fragment;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.menucommons.ui.MenuNavEntryBottomSheetDialogFragment;
import in.swiggy.android.menupage.databinding.b;
import in.swiggy.android.menupage.j;
import in.swiggy.android.menupage.subpages.badgeinfo.viewmodel.a;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/menupage/subpages/badgeinfo/fragment/MenuBadgeInfoBottomSheetFragment;", "Lin/swiggy/android/menucommons/ui/MenuNavEntryBottomSheetDialogFragment;", "Lin/swiggy/android/menupage/subpages/badgeinfo/viewmodel/a;", "Lin/swiggy/android/menupage/databinding/b;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuBadgeInfoBottomSheetFragment extends MenuNavEntryBottomSheetDialogFragment<a, b> {
    public final in.swiggy.android.commonapp.navigator.a Z1;
    public final in.swiggy.android.commonapp.navigator.a a2;
    public final in.swiggy.android.commonapp.navigator.a b2;
    public boolean c2;
    public static final /* synthetic */ k[] e2 = {new MutablePropertyReference1Impl(MenuBadgeInfoBottomSheetFragment.class, "badges", "getBadges()Ljava/util/ArrayList;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, MenuBadgeInfoBottomSheetFragment.class, DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "getRestaurantId()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(MenuBadgeInfoBottomSheetFragment.class, "requestId", "getRequestId()Ljava/lang/String;", 0)};
    public static final e d2 = new e(25);

    public MenuBadgeInfoBottomSheetFragment() {
        super(j.bottom_sheet_menu_badge_info, q.a(a.class));
        this.Z1 = new in.swiggy.android.commonapp.navigator.a(28);
        this.a2 = new in.swiggy.android.commonapp.navigator.a(28);
        this.b2 = new in.swiggy.android.commonapp.navigator.a(28);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, android.view.View.OnClickListener
    public final void onClick(View view) {
        view.getClass();
        if (view.getId() == in.swiggy.android.dls.k.close_halfcard) {
            this.c2 = true;
            ((a) E1()).R3("Cross");
        }
        super.onClick(view);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        if (!this.c2) {
            ((a) E1()).R3("back_button");
        }
        super.onDismiss(dialogInterface);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        a aVar = (a) E1();
        k[] kVarArr = e2;
        aVar.f56553h = (String) this.a2.getValue(this, kVarArr[1]);
        ((a) E1()).f56554i = (String) this.b2.getValue(this, kVarArr[2]);
        ((b) D1()).x.setOnClickListener(new in.swiggy.android.dogallery.ui.a(this, 17));
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final Integer x1() {
        return null;
    }
}
