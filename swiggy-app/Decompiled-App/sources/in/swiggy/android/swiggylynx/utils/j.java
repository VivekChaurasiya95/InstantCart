package in.swiggy.android.swiggylynx.utils;

import android.R;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f66061a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FrameLayout.LayoutParams f66063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f66064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f66065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f66066g;

    public j(SharedPreferences sharedPreferences) {
        this.f66061a = sharedPreferences;
    }

    public final void a() {
        View view = this.b;
        if (view == null) {
            Intrinsics.l("mChildOfContent");
            throw null;
        }
        in.swiggy.android.searchpagecommons.l lVar = new in.swiggy.android.searchpagecommons.l(this, 17);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(view, lVar);
        View view2 = this.b;
        if (view2 == null) {
            Intrinsics.l("mChildOfContent");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        layoutParams.getClass();
        this.f66063d = (FrameLayout.LayoutParams) layoutParams;
        this.f66064e = true;
        View view3 = this.b;
        if (view3 != null) {
            view3.requestApplyInsets();
        } else {
            Intrinsics.l("mChildOfContent");
            throw null;
        }
    }

    public final void b(FragmentActivity fragmentActivity, i iVar) {
        this.f66066g = iVar;
        View viewFindViewById = fragmentActivity != null ? fragmentActivity.findViewById(R.id.content) : null;
        viewFindViewById.getClass();
        View childAt = ((FrameLayout) viewFindViewById).getChildAt(0);
        childAt.getClass();
        this.b = childAt;
        String string = this.f66061a.getString("android_handle_keyboard_state_for_urls", "");
        this.f66065f = string != null ? StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null) : null;
    }

    public final void c() {
        if (this.f66064e) {
            View view = this.b;
            if (view == null) {
                Intrinsics.l("mChildOfContent");
                throw null;
            }
            WeakHashMap weakHashMap = x0.f10008a;
            o0.m(view, null);
            this.f66064e = false;
        }
    }

    public final boolean d(String str) {
        List<String> list = this.f66065f;
        if (list != null) {
            for (String str2 : list) {
                if (com.google.android.play.core.appupdate.b.v0(str2)) {
                    if (Intrinsics.e(str != null ? Boolean.valueOf(StringsKt.K(str, str2, false)) : null, Boolean.TRUE)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
