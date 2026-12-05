package in.swiggy.kmm.asseturlbuilder.v2.transformer;

import androidx.camera.camera2.internal.f2;
import defpackage.e;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.core.f;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.Segment;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b f84712a;
    public static f2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static f f84713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.b f84714d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f84715e;

    public static void a() {
        if (f84715e) {
            return;
        }
        e.f("AssetTransformerSDK is not initialized. Call initialize() first.");
    }

    public static String b(String str) {
        return StringsKt.x0(StringsKt.X(StringsKt.X(StringsKt.X(StringsKt.u0(str).toString(), "https://"), "http://"), "//"), IOUtils.DIR_SEPARATOR_UNIX);
    }

    public static void c(Segment segment, String str) {
        segment.getClass();
        str.getClass();
        a();
        in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b bVar = f84712a;
        if (bVar != null) {
            bVar.a(segment, b(str));
        }
        f2 f2Var = b;
        if (f2Var != null) {
            f2Var.E();
        }
        f fVar = f84713c;
        if (fVar != null) {
            fVar.c();
        }
    }

    public static void d(Segment segment, String str) {
        segment.getClass();
        str.getClass();
        a();
        in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b bVar = f84712a;
        if (bVar != null) {
            bVar.b(segment, b(str));
        }
        f2 f2Var = b;
        if (f2Var != null) {
            f2Var.E();
        }
        f fVar = f84713c;
        if (fVar != null) {
            fVar.c();
        }
    }
}
