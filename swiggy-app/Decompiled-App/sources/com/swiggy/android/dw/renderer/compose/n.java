package com.swiggy.android.dw.renderer.compose;

import android.graphics.Paint;
import android.graphics.Path;
import androidx.compose.runtime.z2;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.android.dw.renderer.compose.theme.typography.V2TypographyRenderingMode;
import com.swiggy.android.dw.schema.model.v1.f1;
import com.swiggy.android.dw.schema.properties.Icon;
import com.swiggy.android.dw.schema.properties.b0;
import com.swiggy.android.dw.schema.properties.c0;
import com.swiggy.android.dw.schema.properties.k8;
import com.swiggy.android.dw.schema.properties.u7;
import in.swiggy.android.menu.header.s;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25521a;

    public /* synthetic */ n(int i2) {
        this.f25521a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f25521a) {
            case 0:
                z2 z2Var = o.f25522a;
                return Boolean.TRUE;
            case 1:
                return com.swiggy.android.dw.renderer.compose.theme.typography.b.f25530a;
            case 2:
                return com.swiggy.android.dw.renderer.compose.theme.typography.b.b;
            case 3:
                return s.K(V2TypographyRenderingMode.TEXT_VIEW_PARITY);
            case 4:
                return s.K(V2TypographyRenderingMode.LEGACY);
            case 5:
                z2 z2Var2 = com.swiggy.android.dw.renderer.compose.utils.res.d.f25569a;
                return null;
            case 6:
                z2 z2Var3 = com.swiggy.android.dw.renderer.compose.view.i.f25616a;
                return Boolean.TRUE;
            case 7:
                z2 z2Var4 = com.swiggy.android.dw.renderer.compose.view.i.f25616a;
                return com.swiggy.android.dw.renderer.compose.view.c.f25606a;
            case 8:
                z2 z2Var5 = com.swiggy.android.dw.renderer.compose.view.n.f25642a;
                return com.swiggy.android.dw.renderer.compose.view.d.f25607a;
            case 9:
                return new Path();
            case 10:
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                return paint;
            case 11:
                Set setB = x0.b(new org.jetbrains.compose.resources.o(EmptySet.f87282a, "composeResources/com.swiggy.android.dw.renderer_compose_beta.generated.resources/drawable/dw_ic_rating_star.xml"));
                setB.getClass();
                return new org.jetbrains.compose.resources.d("drawable:dw_ic_rating_star", setB);
            case 12:
                Set setB2 = x0.b(new org.jetbrains.compose.resources.o(EmptySet.f87282a, "composeResources/com.swiggy.android.dw.renderer_compose_beta.generated.resources/drawable/imagecard_placeholder_light.webp"));
                setB2.getClass();
                return new org.jetbrains.compose.resources.d("drawable:imagecard_placeholder_light", setB2);
            case 13:
                return f1.Companion.serializer();
            case 14:
                return b0.Companion.serializer();
            case 15:
                return new kotlinx.serialization.internal.e(c0.f26141a, 0);
            case 16:
                return new kotlinx.serialization.internal.e(com.swiggy.android.dw.schema.model.v1.a.f25842a, 0);
            case 17:
                return new r0(z1.f88597a, u7.Companion.serializer());
            case 18:
                return new kotlinx.serialization.internal.e(k8.Companion.serializer(), 0);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return b0.Companion.serializer();
            case 20:
                return new kotlinx.serialization.internal.e(c0.f26141a, 0);
            case 21:
                return new kotlinx.serialization.internal.e(com.swiggy.android.dw.schema.model.v1.a.f25842a, 0);
            case 22:
                return new r0(z1.f88597a, u7.Companion.serializer());
            case 23:
                return new kotlinx.serialization.internal.e(k8.Companion.serializer(), 0);
            case 24:
                return f1.Companion.serializer();
            case 25:
                return b0.Companion.serializer();
            case 26:
                return new kotlinx.serialization.internal.e(c0.f26141a, 0);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new r0(z1.f88597a, u7.Companion.serializer());
            case 28:
                return new kotlinx.serialization.internal.e(k8.Companion.serializer(), 0);
            default:
                return Icon.Companion.serializer();
        }
    }
}
