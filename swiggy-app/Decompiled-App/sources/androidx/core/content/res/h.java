package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f9729a;
    public final Configuration b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9730c;

    public h(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f9729a = colorStateList;
        this.b = configuration;
        this.f9730c = theme == null ? 0 : theme.hashCode();
    }
}
