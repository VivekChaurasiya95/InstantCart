package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public final class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Configuration f356f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f357a;
    public Resources.Theme b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Configuration f359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f360e;

    public d(Context context, int i2) {
        super(context);
        this.f357a = i2;
    }

    public final void a(Configuration configuration) {
        if (this.f360e != null) {
            defpackage.e.f("getResources() or getAssets() has already been called");
        } else if (this.f359d == null) {
            this.f359d = new Configuration(configuration);
        } else {
            defpackage.e.f("Override configuration has already been set");
        }
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.b == null) {
            this.b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.b.setTo(theme);
            }
        }
        this.b.applyStyle(this.f357a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f360e == null) {
            Configuration configuration = this.f359d;
            if (configuration == null) {
                this.f360e = super.getResources();
            } else {
                if (Build.VERSION.SDK_INT >= 26) {
                    if (f356f == null) {
                        Configuration configuration2 = new Configuration();
                        configuration2.fontScale = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f356f = configuration2;
                    }
                    if (configuration.equals(f356f)) {
                        this.f360e = super.getResources();
                    }
                }
                this.f360e = createConfigurationContext(this.f359d).getResources();
            }
        }
        return this.f360e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f358c == null) {
            this.f358c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f358c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.b;
        if (theme != null) {
            return theme;
        }
        if (this.f357a == 0) {
            this.f357a = androidx.appcompat.i.Theme_AppCompat_Light;
        }
        b();
        return this.b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i2) {
        if (this.f357a != i2) {
            this.f357a = i2;
            b();
        }
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.b = theme;
    }
}
