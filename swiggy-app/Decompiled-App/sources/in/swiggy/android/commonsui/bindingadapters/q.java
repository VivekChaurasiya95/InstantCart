package in.swiggy.android.commonsui.bindingadapters;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import in.swiggy.android.commonsui.utils.AssetType;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements com.bumptech.glide.request.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32203a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f32204c;

    public q(in.swiggy.android.commonsui.utils.f fVar, String str) {
        this.f32203a = 1;
        this.b = fVar;
        this.f32204c = str;
    }

    public void a(Object obj) {
        switch (this.f32203a) {
            case 0:
                LinkedHashMap linkedHashMap = in.swiggy.android.commonsui.utils.glide.a.f32601a;
                in.swiggy.android.commonsui.utils.glide.a.a((Bitmap) obj, (String) this.f32204c);
                break;
            default:
                ((Function0) this.b).invoke();
                break;
        }
    }

    @Override // com.bumptech.glide.request.f
    public boolean i(GlideException glideException, Object obj, com.bumptech.glide.request.target.i iVar, boolean z) {
        in.swiggy.android.commonsui.utils.f fVar;
        in.swiggy.android.commonsui.utils.f fVar2;
        int i2 = this.f32203a;
        Object obj2 = this.b;
        Object obj3 = this.f32204c;
        switch (i2) {
            case 0:
                if (glideException != null && (fVar = (in.swiggy.android.commonsui.utils.f) obj2) != null) {
                    AssetType assetType = AssetType.IMAGE;
                    String str = (String) obj3;
                    if (str == null) {
                        str = "";
                    }
                    fVar.a(assetType, str, new in.swiggy.android.commonsui.utils.c(glideException));
                    break;
                }
                break;
            case 1:
                if (glideException != null && (fVar2 = (in.swiggy.android.commonsui.utils.f) obj2) != null) {
                    fVar2.a(AssetType.IMAGE, (String) obj3, new in.swiggy.android.commonsui.utils.c(glideException));
                    break;
                }
                break;
            default:
                ((Function0) obj3).invoke();
                break;
        }
        return false;
    }

    @Override // com.bumptech.glide.request.f
    public final boolean k(Object obj, Object obj2, com.bumptech.glide.request.target.i iVar, DataSource dataSource, boolean z) {
        switch (this.f32203a) {
            case 0:
                a((Bitmap) obj);
                break;
            case 1:
                break;
            default:
                a((Drawable) obj);
                break;
        }
        return false;
    }

    public /* synthetic */ q(int i2, Object obj, Object obj2) {
        this.f32203a = i2;
        this.f32204c = obj;
        this.b = obj2;
    }
}
