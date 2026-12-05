package in.swiggy.android.dls.titleBar.delegate;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dls.titleBar.DlsTitleBar;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DlsTitleBar f45282a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Resources.Theme f45283c;

    public b(DlsTitleBar dlsTitleBar, View view) {
        this.f45282a = dlsTitleBar;
        this.b = view;
        ThemeType themeType = ThemeType.LIGHT;
        Context context = dlsTitleBar.getContext();
        context.getClass();
        this.f45283c = u.k0(themeType, context);
    }
}
