package in.swiggy.android.commonsui.bindingadapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.e0 f32215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.e0 f32216e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context, String str, in.swiggy.android.commons.utils.e0 e0Var, in.swiggy.android.commons.utils.e0 e0Var2) {
        super(context, 0, str);
        context.getClass();
        e0Var.getClass();
        e0Var2.getClass();
        this.f32215d = e0Var;
        this.f32216e = e0Var2;
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.r
    public final boolean a(Drawable drawable, Object obj, com.bumptech.glide.request.target.i iVar, DataSource dataSource, boolean z) {
        this.f32216e.run();
        super.a(drawable, obj, iVar, dataSource, z);
        return false;
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.r, com.bumptech.glide.request.f
    public final boolean i(GlideException glideException, Object obj, com.bumptech.glide.request.target.i iVar, boolean z) {
        super.i(glideException, obj, iVar, z);
        this.f32215d.run();
        return true;
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.r, com.bumptech.glide.request.f
    public final /* bridge */ /* synthetic */ boolean k(Object obj, Object obj2, com.bumptech.glide.request.target.i iVar, DataSource dataSource, boolean z) {
        a((Drawable) obj, obj2, iVar, dataSource, z);
        return false;
    }
}
