package kotlin.jvm.internal;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.util.LruCache;
import android.util.TypedValue;
import android.util.Xml;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.compose.foundation.c0;
import androidx.compose.material.d0;
import androidx.compose.material.e1;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.b1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.vector.n0;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.b0;
import androidx.core.view.k2;
import androidx.core.view.o0;
import androidx.core.view.p0;
import androidx.core.view.x0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.j0;
import com.appsflyer.attribution.RequestError;
import com.bumptech.glide.load.engine.g0;
import com.facebook.internal.BoltsMeasurementEventListener;
import com.facebook.network.connectionclass.ConnectionQuality;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.glide.GlideModuleConfiguration;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.theme.ThemeType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.serialization.json.internal.WriteMode;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u {
    public static final int A(Context context) {
        context.getClass();
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static void B(int i2, byte[] bArr, int i3) {
        bArr[i3] = (byte) (i2 >>> 24);
        bArr[i3 + 1] = (byte) (i2 >>> 16);
        bArr[i3 + 2] = (byte) (i2 >>> 8);
        bArr[i3 + 3] = (byte) i2;
    }

    public static void C(int[] iArr, byte[] bArr, int i2) {
        for (int i3 : iArr) {
            B(i3, bArr, i2);
            i2 += 4;
        }
    }

    public static byte[] D(int i2) {
        byte[] bArr = new byte[4];
        B(i2, bArr, 0);
        return bArr;
    }

    public static void E(int i2, byte[] bArr, int i3) {
        bArr[i3] = (byte) i2;
        bArr[i3 + 1] = (byte) (i2 >>> 8);
        bArr[i3 + 2] = (byte) (i2 >>> 16);
        bArr[i3 + 3] = (byte) (i2 >>> 24);
    }

    public static void F(byte[] bArr, int[] iArr) {
        int i2 = 0;
        for (int i3 : iArr) {
            E(i3, bArr, i2);
            i2 += 4;
        }
    }

    public static boolean G(int i2) {
        if (i2 == 0) {
            return false;
        }
        ThreadLocal threadLocal = androidx.core.graphics.b.f9749a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i2);
        int iGreen = Color.green(i2);
        int iBlue = Color.blue(i2);
        if (dArr.length != 3) {
            com.google.gson.internal.c.t("outXyz must have a length of 3.");
            return false;
        }
        double d2 = ((double) iRed) / 255.0d;
        double dPow = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = ((double) iGreen) / 255.0d;
        double dPow2 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        double d4 = ((double) iBlue) / 255.0d;
        double dPow3 = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        double d5 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[1] = d5;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
        return d5 / 100.0d > 0.5d;
    }

    public static boolean H(int i2, Object obj) {
        int arity;
        if (obj instanceof kotlin.f) {
            if (obj instanceof k) {
                arity = ((k) obj).getArity();
            } else if (obj instanceof Function0) {
                arity = 0;
            } else if (obj instanceof Function1) {
                arity = 1;
            } else if (obj instanceof Function2) {
                arity = 2;
            } else if (obj instanceof kotlin.jvm.functions.c) {
                arity = 3;
            } else if (obj instanceof kotlin.jvm.functions.d) {
                arity = 4;
            } else if (obj instanceof kotlin.jvm.functions.e) {
                arity = 5;
            } else if (obj instanceof kotlin.jvm.functions.f) {
                arity = 6;
            } else if (obj instanceof kotlin.jvm.functions.g) {
                arity = 7;
            } else if (obj instanceof kotlin.jvm.functions.h) {
                arity = 8;
            } else if (obj instanceof kotlin.jvm.functions.i) {
                arity = 9;
            } else {
                boolean z = obj instanceof androidx.compose.runtime.internal.c;
                if (z) {
                    arity = 10;
                } else if (z) {
                    arity = 11;
                } else if (z) {
                    arity = 13;
                } else if (z) {
                    arity = 14;
                } else if (z) {
                    arity = 15;
                } else if (z) {
                    arity = 16;
                } else if (z) {
                    arity = 17;
                } else if (z) {
                    arity = 18;
                } else if (z) {
                    arity = 19;
                } else if (z) {
                    arity = 20;
                } else {
                    arity = z ? 21 : -1;
                }
            }
            if (arity == i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(Object obj) {
        if (obj instanceof List) {
            return !(obj instanceof kotlin.jvm.internal.markers.a) || (obj instanceof kotlin.jvm.internal.markers.c);
        }
        return false;
    }

    public static boolean K(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof kotlin.jvm.internal.markers.a) || (obj instanceof kotlin.jvm.internal.markers.e);
        }
        return false;
    }

    public static boolean L(Object obj) {
        if (obj instanceof Map.Entry) {
            return !(obj instanceof kotlin.jvm.internal.markers.a) || (obj instanceof kotlin.jvm.internal.markers.d);
        }
        return false;
    }

    public static boolean M(byte b) {
        return b > -65;
    }

    public static int N(float f2, int i2, int i3) {
        return androidx.core.graphics.b.c(androidx.core.graphics.b.e(i3, Math.round(Color.alpha(i3) * f2)), i2);
    }

    public static int O(byte[] bArr, int i2) {
        return (bArr[i2 + 3] << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static void P(byte[] bArr, int i2, int[] iArr, int i3, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            iArr[i3 + i5] = O(bArr, i2);
            i2 += 4;
        }
    }

    public static long Q(byte[] bArr, int i2) {
        return ((((long) O(bArr, i2 + 4)) & 4294967295L) << 32) | (((long) O(bArr, i2)) & 4294967295L);
    }

    public static void R(byte[] bArr, int i2, long[] jArr) {
        for (int i3 = 0; i3 < jArr.length; i3++) {
            jArr[i3] = Q(bArr, i2);
            i2 += 8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:113:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:119:0x02f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:121:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:128:0x0314 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0316  */
    /* JADX WARN: Code duplicated, block: B:131:0x031d  */
    /* JADX WARN: Code duplicated, block: B:134:0x032d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0330  */
    /* JADX WARN: Code duplicated, block: B:138:0x0336  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:94:0x0256  */
    public static final androidx.compose.ui.res.a S(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, int i2) throws XmlPullParserException, IOException {
        long jB;
        float f2;
        int i3;
        androidx.compose.ui.graphics.vector.e eVar;
        List list;
        List list2;
        androidx.compose.ui.graphics.w wVar;
        int i4;
        int i5;
        int i6;
        androidx.compose.runtime.snapshots.x xVarO;
        int i7;
        Shader shader;
        androidx.compose.ui.graphics.w b1Var;
        Shader shader2;
        androidx.compose.ui.graphics.w b1Var2;
        androidx.compose.ui.graphics.w wVar2;
        int i8;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        androidx.compose.ui.graphics.vector.compat.a aVar = new androidx.compose.ui.graphics.vector.compat.a(xmlResourceParser);
        TypedArray typedArrayM0 = com.bumptech.glide.d.m0(resources, theme, attributeSetAsAttributeSet, androidx.compose.ui.graphics.vector.compat.b.f7274a);
        aVar.b(typedArrayM0.getChangingConfigurations());
        boolean z = !com.bumptech.glide.d.Y(xmlResourceParser, "autoMirrored") ? false : typedArrayM0.getBoolean(5, false);
        aVar.b(typedArrayM0.getChangingConfigurations());
        float fA = aVar.a(typedArrayM0, "viewportWidth", 7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float fA2 = aVar.a(typedArrayM0, "viewportHeight", 8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (fA <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            throw new XmlPullParserException(typedArrayM0.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
        }
        if (fA2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            throw new XmlPullParserException(typedArrayM0.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
        }
        int i9 = 3;
        float dimension = typedArrayM0.getDimension(3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        aVar.b(typedArrayM0.getChangingConfigurations());
        float dimension2 = typedArrayM0.getDimension(2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        aVar.b(typedArrayM0.getChangingConfigurations());
        if (typedArrayM0.hasValue(1)) {
            TypedValue typedValue = new TypedValue();
            typedArrayM0.getValue(1, typedValue);
            if (typedValue.type == 2) {
                jB = androidx.compose.ui.graphics.a0.f7015k;
            } else {
                ColorStateList colorStateListN = com.bumptech.glide.d.N(typedArrayM0, xmlResourceParser, theme);
                aVar.b(typedArrayM0.getChangingConfigurations());
                jB = colorStateListN != null ? i0.b(colorStateListN.getDefaultColor()) : androidx.compose.ui.graphics.a0.f7015k;
            }
        } else {
            jB = androidx.compose.ui.graphics.a0.f7015k;
        }
        int i10 = typedArrayM0.getInt(6, -1);
        aVar.b(typedArrayM0.getChangingConfigurations());
        if (i10 == -1) {
            f2 = dimension2;
            i3 = 5;
        } else if (i10 == 3) {
            f2 = dimension2;
            i3 = 3;
        } else if (i10 == 5) {
            f2 = dimension2;
            i3 = 5;
        } else if (i10 != 9) {
            switch (i10) {
                case 14:
                    f2 = dimension2;
                    i3 = 13;
                    break;
                case 15:
                    i3 = 14;
                    f2 = dimension2;
                    break;
                case 16:
                    f2 = dimension2;
                    i3 = 12;
                    break;
                default:
                    f2 = dimension2;
                    i3 = 5;
                    break;
            }
        } else {
            f2 = dimension2;
            i3 = 9;
        }
        float f3 = dimension / resources.getDisplayMetrics().density;
        float f4 = f2 / resources.getDisplayMetrics().density;
        typedArrayM0.recycle();
        int i11 = 2;
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        androidx.compose.ui.graphics.vector.e eVar2 = new androidx.compose.ui.graphics.vector.e(f3, f4, fA, fA2, jB, i3, z, 1);
        int i12 = 0;
        while (xmlResourceParser.getEventType() != 1 && (xmlResourceParser.getDepth() >= 1 || xmlResourceParser.getEventType() != i9)) {
            XmlPullParser xmlPullParser = aVar.f7272a;
            int eventType = xmlPullParser.getEventType();
            if (eventType == i11) {
                String name = xmlPullParser.getName();
                if (name != null) {
                    int iHashCode = name.hashCode();
                    androidx.work.impl.model.m mVar = aVar.f7273c;
                    if (iHashCode == -1649314686) {
                        eVar = eVar2;
                        if (name.equals("clip-path")) {
                            TypedArray typedArrayM1 = com.bumptech.glide.d.m0(resources, theme, attributeSetAsAttributeSet, androidx.compose.ui.graphics.vector.compat.b.f7276d);
                            aVar.b(typedArrayM1.getChangingConfigurations());
                            String string = typedArrayM1.getString(0);
                            aVar.b(typedArrayM1.getChangingConfigurations());
                            String str = string != null ? string : "";
                            String string2 = typedArrayM1.getString(1);
                            aVar.b(typedArrayM1.getChangingConfigurations());
                            if (string2 == null) {
                                list = androidx.compose.ui.graphics.vector.i0.f7348a;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                mVar.i(string2, arrayList);
                                list = arrayList;
                            }
                            typedArrayM1.recycle();
                            eVar.a(str, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, list);
                            i12++;
                        }
                    } else if (iHashCode != 3433509) {
                        if (iHashCode == 98629247 && name.equals("group")) {
                            TypedArray typedArrayM2 = com.bumptech.glide.d.m0(resources, theme, attributeSetAsAttributeSet, androidx.compose.ui.graphics.vector.compat.b.b);
                            aVar.b(typedArrayM2.getChangingConfigurations());
                            float fA3 = aVar.a(typedArrayM2, "rotation", 5, f5);
                            float f6 = typedArrayM2.getFloat(1, f5);
                            aVar.b(typedArrayM2.getChangingConfigurations());
                            float f7 = typedArrayM2.getFloat(2, f5);
                            aVar.b(typedArrayM2.getChangingConfigurations());
                            float fA4 = aVar.a(typedArrayM2, "scaleX", 3, 1.0f);
                            float fA5 = aVar.a(typedArrayM2, "scaleY", 4, 1.0f);
                            float fA6 = aVar.a(typedArrayM2, "translateX", 6, f5);
                            float fA7 = aVar.a(typedArrayM2, "translateY", 7, f5);
                            String string3 = typedArrayM2.getString(0);
                            aVar.b(typedArrayM2.getChangingConfigurations());
                            String str2 = string3 == null ? "" : string3;
                            typedArrayM2.recycle();
                            eVar2.a(str2, fA3, f6, f7, fA4, fA5, fA6, fA7, androidx.compose.ui.graphics.vector.i0.f7348a);
                        }
                        eVar = eVar2;
                    } else {
                        eVar = eVar2;
                        if (name.equals("path")) {
                            TypedArray typedArrayM3 = com.bumptech.glide.d.m0(resources, theme, attributeSetAsAttributeSet, androidx.compose.ui.graphics.vector.compat.b.f7275c);
                            aVar.b(typedArrayM3.getChangingConfigurations());
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") == null) {
                                com.google.gson.internal.c.t("No path data available");
                                return null;
                            }
                            String string4 = typedArrayM3.getString(0);
                            aVar.b(typedArrayM3.getChangingConfigurations());
                            String str3 = string4 == null ? "" : string4;
                            String string5 = typedArrayM3.getString(2);
                            aVar.b(typedArrayM3.getChangingConfigurations());
                            if (string5 == null) {
                                list2 = androidx.compose.ui.graphics.vector.i0.f7348a;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                mVar.i(string5, arrayList2);
                                list2 = arrayList2;
                            }
                            androidx.compose.runtime.snapshots.x xVarO2 = com.bumptech.glide.d.O(typedArrayM3, xmlPullParser, theme, "fillColor", 1);
                            aVar.b(typedArrayM3.getChangingConfigurations());
                            float fA8 = aVar.a(typedArrayM3, "fillAlpha", 12, 1.0f);
                            if (com.bumptech.glide.d.Y(xmlPullParser, "strokeLineCap")) {
                                wVar = null;
                                i4 = typedArrayM3.getInt(8, -1);
                            } else {
                                i4 = -1;
                                wVar = null;
                            }
                            aVar.b(typedArrayM3.getChangingConfigurations());
                            if (i4 == 0) {
                                i5 = 0;
                            } else if (i4 == 1) {
                                i5 = 1;
                            } else if (i4 != 2) {
                                i5 = 0;
                            } else {
                                i5 = 2;
                            }
                            int i13 = !com.bumptech.glide.d.Y(xmlPullParser, "strokeLineJoin") ? -1 : typedArrayM3.getInt(9, -1);
                            aVar.b(typedArrayM3.getChangingConfigurations());
                            if (i13 != 0) {
                                if (i13 == 1) {
                                    i6 = 1;
                                } else if (i13 == 2) {
                                    i6 = 2;
                                }
                                float fA9 = aVar.a(typedArrayM3, "strokeMiterLimit", 10, 4.0f);
                                xVarO = com.bumptech.glide.d.O(typedArrayM3, xmlPullParser, theme, "strokeColor", 3);
                                aVar.b(typedArrayM3.getChangingConfigurations());
                                float fA10 = aVar.a(typedArrayM3, "strokeAlpha", 11, 1.0f);
                                float fA11 = aVar.a(typedArrayM3, "strokeWidth", 4, 1.0f);
                                float fA12 = aVar.a(typedArrayM3, "trimPathEnd", 6, 1.0f);
                                float fA13 = aVar.a(typedArrayM3, "trimPathOffset", 7, f5);
                                float fA14 = aVar.a(typedArrayM3, "trimPathStart", 5, f5);
                                if (com.bumptech.glide.d.Y(xmlPullParser, "fillType")) {
                                    i7 = typedArrayM3.getInt(13, 0);
                                } else {
                                    i7 = 0;
                                }
                                aVar.b(typedArrayM3.getChangingConfigurations());
                                typedArrayM3.recycle();
                                shader = (Shader) xVarO2.b;
                                if (shader == null && xVarO2.f6788a == 0) {
                                    b1Var = wVar;
                                } else if (shader != null) {
                                    b1Var = in.swiggy.android.swiggylynx.utils.f.d(shader);
                                } else {
                                    b1Var = new b1(i0.b(xVarO2.f6788a));
                                }
                                shader2 = (Shader) xVarO.b;
                                if (shader2 != null && xVarO.f6788a == 0) {
                                    wVar2 = wVar;
                                } else {
                                    if (shader2 != null) {
                                        b1Var2 = in.swiggy.android.swiggylynx.utils.f.d(shader2);
                                    } else {
                                        b1Var2 = new b1(i0.b(xVarO.f6788a));
                                    }
                                    wVar2 = b1Var2;
                                }
                                if (i7 == 0) {
                                    i8 = 0;
                                } else {
                                    i8 = 1;
                                }
                                if (eVar.f7307k) {
                                    androidx.compose.ui.internal.a.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                }
                                ((androidx.compose.ui.graphics.vector.d) androidx.camera.camera2.internal.l.g(1, eVar.f7305i)).f7285j.add(new n0(str3, list2, i8, b1Var, fA8, wVar2, fA10, fA11, i5, i6, fA9, fA14, fA12, fA13));
                            }
                            i6 = 0;
                            float fA15 = aVar.a(typedArrayM3, "strokeMiterLimit", 10, 4.0f);
                            xVarO = com.bumptech.glide.d.O(typedArrayM3, xmlPullParser, theme, "strokeColor", 3);
                            aVar.b(typedArrayM3.getChangingConfigurations());
                            float fA16 = aVar.a(typedArrayM3, "strokeAlpha", 11, 1.0f);
                            float fA17 = aVar.a(typedArrayM3, "strokeWidth", 4, 1.0f);
                            float fA18 = aVar.a(typedArrayM3, "trimPathEnd", 6, 1.0f);
                            float fA19 = aVar.a(typedArrayM3, "trimPathOffset", 7, f5);
                            float fA110 = aVar.a(typedArrayM3, "trimPathStart", 5, f5);
                            if (com.bumptech.glide.d.Y(xmlPullParser, "fillType")) {
                                i7 = 0;
                            } else {
                                i7 = typedArrayM3.getInt(13, 0);
                            }
                            aVar.b(typedArrayM3.getChangingConfigurations());
                            typedArrayM3.recycle();
                            shader = (Shader) xVarO2.b;
                            if (shader == null) {
                                b1Var = wVar;
                            } else if (shader != null) {
                                b1Var = in.swiggy.android.swiggylynx.utils.f.d(shader);
                            } else {
                                b1Var = new b1(i0.b(xVarO2.f6788a));
                            }
                            shader2 = (Shader) xVarO.b;
                            if (shader2 != null) {
                                if (shader2 != null) {
                                    b1Var2 = in.swiggy.android.swiggylynx.utils.f.d(shader2);
                                } else {
                                    b1Var2 = new b1(i0.b(xVarO.f6788a));
                                }
                                wVar2 = b1Var2;
                            } else {
                                wVar2 = wVar;
                            }
                            if (i7 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 1;
                            }
                            if (eVar.f7307k) {
                                androidx.compose.ui.internal.a.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            }
                            ((androidx.compose.ui.graphics.vector.d) androidx.camera.camera2.internal.l.g(1, eVar.f7305i)).f7285j.add(new n0(str3, list2, i8, b1Var, fA8, wVar2, fA16, fA17, i5, i6, fA15, fA110, fA18, fA19));
                        }
                    }
                } else {
                    eVar = eVar2;
                }
            } else if (eventType == i9 && "group".equals(xmlPullParser.getName())) {
                int i14 = i12 + 1;
                for (int i15 = 0; i15 < i14; i15++) {
                    eVar2.d();
                }
                eVar = eVar2;
                i12 = 0;
            } else {
                eVar = eVar2;
            }
            xmlResourceParser.next();
            eVar2 = eVar;
            i9 = 3;
            i11 = 2;
            f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        return new androidx.compose.ui.res.a(eVar2.c(), i2 | aVar.b);
    }

    public static void T(long j2, byte[] bArr, int i2) {
        B((int) (j2 >>> 32), bArr, i2);
        B((int) (j2 & 4294967295L), bArr, i2 + 4);
    }

    public static void U(long j2, byte[] bArr, int i2) {
        E((int) (4294967295L & j2), bArr, i2);
        E((int) (j2 >>> 32), bArr, i2 + 4);
    }

    public static void V(long[] jArr, byte[] bArr, int i2) {
        for (long j2 : jArr) {
            U(j2, bArr, i2);
            i2 += 8;
        }
    }

    public static void W(EditText editText, boolean z) {
        editText.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, editText.getResources().getDrawable(z ? in.swiggy.android.commonsui.ui.h.v2_tick_rounded : in.swiggy.android.commonsui.ui.h.v2_blank_24dp), (Drawable) null);
    }

    public static final void Y(View view) {
        view.getClass();
        if (!view.isAttachedToWindow()) {
            view.addOnAttachStateChangeListener(new androidx.databinding.u(2));
            return;
        }
        if (Build.VERSION.SDK_INT > 27) {
            view.requestApplyInsets();
            return;
        }
        WeakHashMap weakHashMap = x0.f10008a;
        k2 k2VarA = p0.a(view);
        if (k2VarA != null) {
            x0.d(view, k2VarA);
        } else {
            view.requestApplyInsets();
        }
    }

    public static final float Z(long j2, float f2, androidx.compose.ui.unit.d dVar) {
        if (androidx.compose.ui.unit.o.a(j2, androidx.compose.ui.unit.o.f8739c)) {
            return f2;
        }
        long jB = androidx.compose.ui.unit.o.b(j2);
        if (androidx.compose.ui.unit.p.a(jB, 4294967296L)) {
            return dVar.U(j2);
        }
        if (androidx.compose.ui.unit.p.a(jB, 8589934592L)) {
            return androidx.compose.ui.unit.o.c(j2) * f2;
        }
        return Float.NaN;
    }

    public static final androidx.compose.ui.geometry.c a(long j2, long j3) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        return new androidx.compose.ui.geometry.c(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i3));
    }

    public static final float a0(long j2, float f2, androidx.compose.ui.unit.d dVar) {
        float fC;
        long jB = androidx.compose.ui.unit.o.b(j2);
        if (androidx.compose.ui.unit.p.a(jB, 4294967296L)) {
            if (dVar.s0() <= 1.05d) {
                return dVar.U(j2);
            }
            fC = androidx.compose.ui.unit.o.c(j2) / androidx.compose.ui.unit.o.c(dVar.B(f2));
        } else {
            if (!androidx.compose.ui.unit.p.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = androidx.compose.ui.unit.o.c(j2);
        }
        return fC * f2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0126  */
    /* JADX WARN: Code duplicated, block: B:103:0x012a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0136  */
    /* JADX WARN: Code duplicated, block: B:106:0x0183  */
    /* JADX WARN: Code duplicated, block: B:109:0x0193  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00be  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0100  */
    /* JADX WARN: Code duplicated, block: B:91:0x0103  */
    /* JADX WARN: Code duplicated, block: B:93:0x0107  */
    /* JADX WARN: Code duplicated, block: B:96:0x010e  */
    /* JADX WARN: Code duplicated, block: B:99:0x011f  */
    public static final void b(androidx.compose.ui.q qVar, z0 z0Var, long j2, long j3, c0 c0Var, float f2, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        z0 z0Var2;
        long jG;
        long jB;
        int i5;
        c0 c0Var2;
        int i6;
        int i7;
        float f3;
        int i8;
        androidx.compose.runtime.internal.f fVar2;
        boolean z;
        final androidx.compose.ui.q qVar2;
        final z0 z0Var3;
        final long j4;
        final long j5;
        final c0 c0Var3;
        final float f4;
        y1 y1VarW;
        androidx.compose.ui.q qVar3;
        final androidx.compose.ui.q qVar4;
        final float f5;
        final z0 z0Var4;
        final long j6;
        final c0 c0Var4;
        int i9;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(174096871);
        int i10 = i3 & 1;
        if (i10 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 == 0) {
            if ((i2 & 48) == 0) {
                z0Var2 = z0Var;
                i4 |= i0Var.g(z0Var2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if ((i3 & 4) == 0) {
                    jG = j2;
                    int i12 = i0Var.f(jG) ? 256 : 128;
                    i4 |= i12;
                } else {
                    jG = j2;
                }
                i4 |= i12;
            } else {
                jG = j2;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    jB = j3;
                    int i13 = i0Var.f(jB) ? Barcode.FORMAT_PDF417 : 1024;
                    i4 |= i13;
                } else {
                    jB = j3;
                }
                i4 |= i13;
            } else {
                jB = j3;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    c0Var2 = c0Var;
                    if (i0Var.g(c0Var2)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    if ((196608 & i2) == 0) {
                        f3 = f2;
                        if (i0Var.d(f3)) {
                            i8 = 131072;
                        } else {
                            i8 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i4 |= i8;
                    }
                    if ((1572864 & i2) == 0) {
                        fVar2 = fVar;
                        if (i0Var.i(fVar2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i4 |= i9;
                    } else {
                        fVar2 = fVar;
                    }
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i4 & 1, z)) {
                        i0Var.e0();
                        if ((i2 & 1) != 0 || i0Var.F()) {
                            if (i10 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar;
                            }
                            if (i11 != 0) {
                                z0Var2 = i0.b;
                            }
                            if ((i3 & 4) != 0) {
                                jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                            }
                            if ((i3 & 8) != 0) {
                                jB = d0.b(jG, i0Var);
                            }
                            if (i5 != 0) {
                                c0Var2 = null;
                            }
                            if (i7 != 0) {
                                qVar4 = qVar3;
                                f5 = 0.0f;
                                z0Var4 = z0Var2;
                                j6 = jG;
                                c0Var4 = c0Var2;
                            } else {
                                qVar4 = qVar3;
                            }
                            i0Var.t();
                            androidx.compose.runtime.x xVar = e1.b;
                            final float f6 = ((androidx.compose.ui.unit.g) i0Var.k(xVar)).f8729a + f5;
                            final androidx.compose.runtime.internal.f fVar3 = fVar2;
                            androidx.compose.runtime.j.b(new w1[]{androidx.compose.material.i0.f5646a.a(new androidx.compose.ui.graphics.a0(jB)), xVar.a(new androidx.compose.ui.unit.g(f6))}, androidx.compose.runtime.internal.g.d(-2004281689, new Function2() { // from class: androidx.compose.material.y3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                                    int iIntValue = ((Integer) obj2).intValue();
                                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        androidx.compose.ui.q qVarF0 = kotlin.jvm.internal.u.f0(qVar4, z0Var4, kotlin.jvm.internal.u.g0(j6, (o0) i0Var2.k(e1.f5543a), f6, i0Var2), c0Var4, f5);
                                        Object objU = i0Var2.U();
                                        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                                        if (objU == w0Var) {
                                            objU = new androidx.compose.foundation.text.v0(9);
                                            i0Var2.t0(objU);
                                        }
                                        androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarF0, false, (Function1) objU);
                                        Unit unit = Unit.f87273a;
                                        Object objU2 = i0Var2.U();
                                        if (objU2 == w0Var) {
                                            objU2 = c4.f5499a;
                                            i0Var2.t0(objU2);
                                        }
                                        androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarB, unit, (PointerInputEventHandler) objU2);
                                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
                                        int iJ = androidx.compose.runtime.t.j(i0Var2);
                                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarA);
                                        androidx.compose.ui.node.g.N0.getClass();
                                        Function0 function0 = androidx.compose.ui.node.f.b;
                                        i0Var2.n0();
                                        if (i0Var2.S) {
                                            i0Var2.l(function0);
                                        } else {
                                            i0Var2.w0();
                                        }
                                        androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                                        Function2 function2 = androidx.compose.ui.node.f.f7800j;
                                        if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                                            defpackage.w.A(iJ, i0Var2, iJ, function2);
                                        }
                                        androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                                        defpackage.w.B(0, fVar3, i0Var2, true);
                                    } else {
                                        i0Var2.c0();
                                    }
                                    return Unit.f87273a;
                                }
                            }, i0Var), i0Var, 56);
                            j5 = jB;
                            qVar2 = qVar4;
                            z0Var3 = z0Var4;
                            j4 = j6;
                            c0Var3 = c0Var4;
                            f4 = f5;
                        } else {
                            i0Var.c0();
                            qVar4 = qVar;
                        }
                        z0Var4 = z0Var2;
                        j6 = jG;
                        c0Var4 = c0Var2;
                        f5 = f3;
                        i0Var.t();
                        androidx.compose.runtime.x xVar2 = e1.b;
                        final float f7 = ((androidx.compose.ui.unit.g) i0Var.k(xVar2)).f8729a + f5;
                        final androidx.compose.runtime.internal.f fVar4 = fVar2;
                        androidx.compose.runtime.j.b(new w1[]{androidx.compose.material.i0.f5646a.a(new androidx.compose.ui.graphics.a0(jB)), xVar2.a(new androidx.compose.ui.unit.g(f7))}, androidx.compose.runtime.internal.g.d(-2004281689, new Function2() { // from class: androidx.compose.material.y3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    androidx.compose.ui.q qVarF0 = kotlin.jvm.internal.u.f0(qVar4, z0Var4, kotlin.jvm.internal.u.g0(j6, (o0) i0Var2.k(e1.f5543a), f7, i0Var2), c0Var4, f5);
                                    Object objU = i0Var2.U();
                                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                                    if (objU == w0Var) {
                                        objU = new androidx.compose.foundation.text.v0(9);
                                        i0Var2.t0(objU);
                                    }
                                    androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarF0, false, (Function1) objU);
                                    Unit unit = Unit.f87273a;
                                    Object objU2 = i0Var2.U();
                                    if (objU2 == w0Var) {
                                        objU2 = c4.f5499a;
                                        i0Var2.t0(objU2);
                                    }
                                    androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarB, unit, (PointerInputEventHandler) objU2);
                                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
                                    int iJ = androidx.compose.runtime.t.j(i0Var2);
                                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarA);
                                    androidx.compose.ui.node.g.N0.getClass();
                                    Function0 function0 = androidx.compose.ui.node.f.b;
                                    i0Var2.n0();
                                    if (i0Var2.S) {
                                        i0Var2.l(function0);
                                    } else {
                                        i0Var2.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                                    Function2 function2 = androidx.compose.ui.node.f.f7800j;
                                    if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                                        defpackage.w.A(iJ, i0Var2, iJ, function2);
                                    }
                                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                                    defpackage.w.B(0, fVar4, i0Var2, true);
                                } else {
                                    i0Var2.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var), i0Var, 56);
                        j5 = jB;
                        qVar2 = qVar4;
                        z0Var3 = z0Var4;
                        j4 = j6;
                        c0Var3 = c0Var4;
                        f4 = f5;
                    } else {
                        i0Var.c0();
                        qVar2 = qVar;
                        z0Var3 = z0Var2;
                        j4 = jG;
                        j5 = jB;
                        c0Var3 = c0Var2;
                        f4 = f3;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.z3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                kotlin.jvm.internal.u.b(qVar2, z0Var3, j4, j5, c0Var3, f4, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 196608;
                f3 = f2;
                if ((1572864 & i2) == 0) {
                    fVar2 = fVar;
                    if (i0Var.i(fVar2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i4 |= i9;
                } else {
                    fVar2 = fVar;
                }
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    i0Var.e0();
                    if ((i2 & 1) != 0) {
                        if (i10 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i11 != 0) {
                            z0Var2 = i0.b;
                        }
                        if ((i3 & 4) != 0) {
                            jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                        }
                        if ((i3 & 8) != 0) {
                            jB = d0.b(jG, i0Var);
                        }
                        if (i5 != 0) {
                            c0Var2 = null;
                        }
                        if (i7 != 0) {
                            qVar4 = qVar3;
                            f5 = 0.0f;
                            z0Var4 = z0Var2;
                            j6 = jG;
                            c0Var4 = c0Var2;
                        } else {
                            qVar4 = qVar3;
                            z0Var4 = z0Var2;
                            j6 = jG;
                            c0Var4 = c0Var2;
                            f5 = f3;
                        }
                    } else {
                        if (i10 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i11 != 0) {
                            z0Var2 = i0.b;
                        }
                        if ((i3 & 4) != 0) {
                            jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                        }
                        if ((i3 & 8) != 0) {
                            jB = d0.b(jG, i0Var);
                        }
                        if (i5 != 0) {
                            c0Var2 = null;
                        }
                        if (i7 != 0) {
                            qVar4 = qVar3;
                            f5 = 0.0f;
                            z0Var4 = z0Var2;
                            j6 = jG;
                            c0Var4 = c0Var2;
                        } else {
                            qVar4 = qVar3;
                            z0Var4 = z0Var2;
                            j6 = jG;
                            c0Var4 = c0Var2;
                            f5 = f3;
                        }
                    }
                    i0Var.t();
                    androidx.compose.runtime.x xVar3 = e1.b;
                    final float f8 = ((androidx.compose.ui.unit.g) i0Var.k(xVar3)).f8729a + f5;
                    final androidx.compose.runtime.internal.f fVar5 = fVar2;
                    androidx.compose.runtime.j.b(new w1[]{androidx.compose.material.i0.f5646a.a(new androidx.compose.ui.graphics.a0(jB)), xVar3.a(new androidx.compose.ui.unit.g(f8))}, androidx.compose.runtime.internal.g.d(-2004281689, new Function2() { // from class: androidx.compose.material.y3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                androidx.compose.ui.q qVarF0 = kotlin.jvm.internal.u.f0(qVar4, z0Var4, kotlin.jvm.internal.u.g0(j6, (o0) i0Var2.k(e1.f5543a), f8, i0Var2), c0Var4, f5);
                                Object objU = i0Var2.U();
                                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                                if (objU == w0Var) {
                                    objU = new androidx.compose.foundation.text.v0(9);
                                    i0Var2.t0(objU);
                                }
                                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarF0, false, (Function1) objU);
                                Unit unit = Unit.f87273a;
                                Object objU2 = i0Var2.U();
                                if (objU2 == w0Var) {
                                    objU2 = c4.f5499a;
                                    i0Var2.t0(objU2);
                                }
                                androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarB, unit, (PointerInputEventHandler) objU2);
                                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
                                int iJ = androidx.compose.runtime.t.j(i0Var2);
                                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarA);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function0 = androidx.compose.ui.node.f.b;
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function0);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                                Function2 function2 = androidx.compose.ui.node.f.f7800j;
                                if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                                    defpackage.w.A(iJ, i0Var2, iJ, function2);
                                }
                                androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                                defpackage.w.B(0, fVar5, i0Var2, true);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, 56);
                    j5 = jB;
                    qVar2 = qVar4;
                    z0Var3 = z0Var4;
                    j4 = j6;
                    c0Var3 = c0Var4;
                    f4 = f5;
                } else {
                    i0Var.c0();
                    qVar2 = qVar;
                    z0Var3 = z0Var2;
                    j4 = jG;
                    j5 = jB;
                    c0Var3 = c0Var2;
                    f4 = f3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.z3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            kotlin.jvm.internal.u.b(qVar2, z0Var3, j4, j5, c0Var3, f4, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 24576;
            c0Var2 = c0Var;
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    f3 = f2;
                    if (i0Var.d(f3)) {
                        i8 = 131072;
                    } else {
                        i8 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i8;
                }
                if ((1572864 & i2) == 0) {
                    fVar2 = fVar;
                    if (i0Var.i(fVar2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i4 |= i9;
                } else {
                    fVar2 = fVar;
                }
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    i0Var.e0();
                    if ((i2 & 1) != 0) {
                        if (i10 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i11 != 0) {
                            z0Var2 = i0.b;
                        }
                        if ((i3 & 4) != 0) {
                            jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                        }
                        if ((i3 & 8) != 0) {
                            jB = d0.b(jG, i0Var);
                        }
                        if (i5 != 0) {
                            c0Var2 = null;
                        }
                        if (i7 != 0) {
                            qVar4 = qVar3;
                            f5 = 0.0f;
                            z0Var4 = z0Var2;
                            j6 = jG;
                            c0Var4 = c0Var2;
                        } else {
                            qVar4 = qVar3;
                            z0Var4 = z0Var2;
                            j6 = jG;
                            c0Var4 = c0Var2;
                            f5 = f3;
                        }
                    } else {
                        if (i10 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i11 != 0) {
                            z0Var2 = i0.b;
                        }
                        if ((i3 & 4) != 0) {
                            jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                        }
                        if ((i3 & 8) != 0) {
                            jB = d0.b(jG, i0Var);
                        }
                        if (i5 != 0) {
                            c0Var2 = null;
                        }
                        if (i7 != 0) {
                            qVar4 = qVar3;
                            f5 = 0.0f;
                            z0Var4 = z0Var2;
                            j6 = jG;
                            c0Var4 = c0Var2;
                        } else {
                            qVar4 = qVar3;
                            z0Var4 = z0Var2;
                            j6 = jG;
                            c0Var4 = c0Var2;
                            f5 = f3;
                        }
                    }
                    i0Var.t();
                    androidx.compose.runtime.x xVar4 = e1.b;
                    final float f9 = ((androidx.compose.ui.unit.g) i0Var.k(xVar4)).f8729a + f5;
                    final androidx.compose.runtime.internal.f fVar6 = fVar2;
                    androidx.compose.runtime.j.b(new w1[]{androidx.compose.material.i0.f5646a.a(new androidx.compose.ui.graphics.a0(jB)), xVar4.a(new androidx.compose.ui.unit.g(f9))}, androidx.compose.runtime.internal.g.d(-2004281689, new Function2() { // from class: androidx.compose.material.y3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                androidx.compose.ui.q qVarF0 = kotlin.jvm.internal.u.f0(qVar4, z0Var4, kotlin.jvm.internal.u.g0(j6, (o0) i0Var2.k(e1.f5543a), f9, i0Var2), c0Var4, f5);
                                Object objU = i0Var2.U();
                                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                                if (objU == w0Var) {
                                    objU = new androidx.compose.foundation.text.v0(9);
                                    i0Var2.t0(objU);
                                }
                                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarF0, false, (Function1) objU);
                                Unit unit = Unit.f87273a;
                                Object objU2 = i0Var2.U();
                                if (objU2 == w0Var) {
                                    objU2 = c4.f5499a;
                                    i0Var2.t0(objU2);
                                }
                                androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarB, unit, (PointerInputEventHandler) objU2);
                                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
                                int iJ = androidx.compose.runtime.t.j(i0Var2);
                                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarA);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function0 = androidx.compose.ui.node.f.b;
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function0);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                                Function2 function2 = androidx.compose.ui.node.f.f7800j;
                                if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                                    defpackage.w.A(iJ, i0Var2, iJ, function2);
                                }
                                androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                                defpackage.w.B(0, fVar6, i0Var2, true);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, 56);
                    j5 = jB;
                    qVar2 = qVar4;
                    z0Var3 = z0Var4;
                    j4 = j6;
                    c0Var3 = c0Var4;
                    f4 = f5;
                } else {
                    i0Var.c0();
                    qVar2 = qVar;
                    z0Var3 = z0Var2;
                    j4 = jG;
                    j5 = jB;
                    c0Var3 = c0Var2;
                    f4 = f3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.z3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            kotlin.jvm.internal.u.b(qVar2, z0Var3, j4, j5, c0Var3, f4, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 196608;
            f3 = f2;
            if ((1572864 & i2) == 0) {
                fVar2 = fVar;
                if (i0Var.i(fVar2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i4 |= i9;
            } else {
                fVar2 = fVar;
            }
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i10 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i11 != 0) {
                        z0Var2 = i0.b;
                    }
                    if ((i3 & 4) != 0) {
                        jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                    }
                    if ((i3 & 8) != 0) {
                        jB = d0.b(jG, i0Var);
                    }
                    if (i5 != 0) {
                        c0Var2 = null;
                    }
                    if (i7 != 0) {
                        qVar4 = qVar3;
                        f5 = 0.0f;
                        z0Var4 = z0Var2;
                        j6 = jG;
                        c0Var4 = c0Var2;
                    } else {
                        qVar4 = qVar3;
                        z0Var4 = z0Var2;
                        j6 = jG;
                        c0Var4 = c0Var2;
                        f5 = f3;
                    }
                } else {
                    if (i10 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i11 != 0) {
                        z0Var2 = i0.b;
                    }
                    if ((i3 & 4) != 0) {
                        jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                    }
                    if ((i3 & 8) != 0) {
                        jB = d0.b(jG, i0Var);
                    }
                    if (i5 != 0) {
                        c0Var2 = null;
                    }
                    if (i7 != 0) {
                        qVar4 = qVar3;
                        f5 = 0.0f;
                        z0Var4 = z0Var2;
                        j6 = jG;
                        c0Var4 = c0Var2;
                    } else {
                        qVar4 = qVar3;
                        z0Var4 = z0Var2;
                        j6 = jG;
                        c0Var4 = c0Var2;
                        f5 = f3;
                    }
                }
                i0Var.t();
                androidx.compose.runtime.x xVar5 = e1.b;
                final float f10 = ((androidx.compose.ui.unit.g) i0Var.k(xVar5)).f8729a + f5;
                final androidx.compose.runtime.internal.f fVar7 = fVar2;
                androidx.compose.runtime.j.b(new w1[]{androidx.compose.material.i0.f5646a.a(new androidx.compose.ui.graphics.a0(jB)), xVar5.a(new androidx.compose.ui.unit.g(f10))}, androidx.compose.runtime.internal.g.d(-2004281689, new Function2() { // from class: androidx.compose.material.y3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                        if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                            androidx.compose.ui.q qVarF0 = kotlin.jvm.internal.u.f0(qVar4, z0Var4, kotlin.jvm.internal.u.g0(j6, (o0) i0Var2.k(e1.f5543a), f10, i0Var2), c0Var4, f5);
                            Object objU = i0Var2.U();
                            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                            if (objU == w0Var) {
                                objU = new androidx.compose.foundation.text.v0(9);
                                i0Var2.t0(objU);
                            }
                            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarF0, false, (Function1) objU);
                            Unit unit = Unit.f87273a;
                            Object objU2 = i0Var2.U();
                            if (objU2 == w0Var) {
                                objU2 = c4.f5499a;
                                i0Var2.t0(objU2);
                            }
                            androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarB, unit, (PointerInputEventHandler) objU2);
                            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
                            int iJ = androidx.compose.runtime.t.j(i0Var2);
                            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarA);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function0 = androidx.compose.ui.node.f.b;
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function0);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                            Function2 function2 = androidx.compose.ui.node.f.f7800j;
                            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                                defpackage.w.A(iJ, i0Var2, iJ, function2);
                            }
                            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                            defpackage.w.B(0, fVar7, i0Var2, true);
                        } else {
                            i0Var2.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 56);
                j5 = jB;
                qVar2 = qVar4;
                z0Var3 = z0Var4;
                j4 = j6;
                c0Var3 = c0Var4;
                f4 = f5;
            } else {
                i0Var.c0();
                qVar2 = qVar;
                z0Var3 = z0Var2;
                j4 = jG;
                j5 = jB;
                c0Var3 = c0Var2;
                f4 = f3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.z3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        kotlin.jvm.internal.u.b(qVar2, z0Var3, j4, j5, c0Var3, f4, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 48;
        z0Var2 = z0Var;
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                jG = j2;
                if (i0Var.f(jG)) {
                }
                i4 |= i12;
            } else {
                jG = j2;
            }
            i4 |= i12;
        } else {
            jG = j2;
        }
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                jB = j3;
                if (i0Var.f(jB)) {
                }
                i4 |= i13;
            } else {
                jB = j3;
            }
            i4 |= i13;
        } else {
            jB = j3;
        }
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i2 & 24576) == 0) {
                c0Var2 = c0Var;
                if (i0Var.g(c0Var2)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    f3 = f2;
                    if (i0Var.d(f3)) {
                        i8 = 131072;
                    } else {
                        i8 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i8;
                }
                if ((1572864 & i2) == 0) {
                    fVar2 = fVar;
                    if (i0Var.i(fVar2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i4 |= i9;
                } else {
                    fVar2 = fVar;
                }
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    i0Var.e0();
                    if ((i2 & 1) != 0) {
                        if (i10 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i11 != 0) {
                            z0Var2 = i0.b;
                        }
                        if ((i3 & 4) != 0) {
                            jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                        }
                        if ((i3 & 8) != 0) {
                            jB = d0.b(jG, i0Var);
                        }
                        if (i5 != 0) {
                            c0Var2 = null;
                        }
                        if (i7 != 0) {
                            qVar4 = qVar3;
                            f5 = 0.0f;
                            z0Var4 = z0Var2;
                            j6 = jG;
                            c0Var4 = c0Var2;
                        } else {
                            qVar4 = qVar3;
                            z0Var4 = z0Var2;
                            j6 = jG;
                            c0Var4 = c0Var2;
                            f5 = f3;
                        }
                    } else {
                        if (i10 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if (i11 != 0) {
                            z0Var2 = i0.b;
                        }
                        if ((i3 & 4) != 0) {
                            jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                        }
                        if ((i3 & 8) != 0) {
                            jB = d0.b(jG, i0Var);
                        }
                        if (i5 != 0) {
                            c0Var2 = null;
                        }
                        if (i7 != 0) {
                            qVar4 = qVar3;
                            f5 = 0.0f;
                            z0Var4 = z0Var2;
                            j6 = jG;
                            c0Var4 = c0Var2;
                        } else {
                            qVar4 = qVar3;
                            z0Var4 = z0Var2;
                            j6 = jG;
                            c0Var4 = c0Var2;
                            f5 = f3;
                        }
                    }
                    i0Var.t();
                    androidx.compose.runtime.x xVar6 = e1.b;
                    final float f11 = ((androidx.compose.ui.unit.g) i0Var.k(xVar6)).f8729a + f5;
                    final androidx.compose.runtime.internal.f fVar8 = fVar2;
                    androidx.compose.runtime.j.b(new w1[]{androidx.compose.material.i0.f5646a.a(new androidx.compose.ui.graphics.a0(jB)), xVar6.a(new androidx.compose.ui.unit.g(f11))}, androidx.compose.runtime.internal.g.d(-2004281689, new Function2() { // from class: androidx.compose.material.y3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                androidx.compose.ui.q qVarF0 = kotlin.jvm.internal.u.f0(qVar4, z0Var4, kotlin.jvm.internal.u.g0(j6, (o0) i0Var2.k(e1.f5543a), f11, i0Var2), c0Var4, f5);
                                Object objU = i0Var2.U();
                                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                                if (objU == w0Var) {
                                    objU = new androidx.compose.foundation.text.v0(9);
                                    i0Var2.t0(objU);
                                }
                                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarF0, false, (Function1) objU);
                                Unit unit = Unit.f87273a;
                                Object objU2 = i0Var2.U();
                                if (objU2 == w0Var) {
                                    objU2 = c4.f5499a;
                                    i0Var2.t0(objU2);
                                }
                                androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarB, unit, (PointerInputEventHandler) objU2);
                                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
                                int iJ = androidx.compose.runtime.t.j(i0Var2);
                                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarA);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function0 = androidx.compose.ui.node.f.b;
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function0);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                                Function2 function2 = androidx.compose.ui.node.f.f7800j;
                                if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                                    defpackage.w.A(iJ, i0Var2, iJ, function2);
                                }
                                androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                                defpackage.w.B(0, fVar8, i0Var2, true);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, 56);
                    j5 = jB;
                    qVar2 = qVar4;
                    z0Var3 = z0Var4;
                    j4 = j6;
                    c0Var3 = c0Var4;
                    f4 = f5;
                } else {
                    i0Var.c0();
                    qVar2 = qVar;
                    z0Var3 = z0Var2;
                    j4 = jG;
                    j5 = jB;
                    c0Var3 = c0Var2;
                    f4 = f3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.z3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            kotlin.jvm.internal.u.b(qVar2, z0Var3, j4, j5, c0Var3, f4, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 196608;
            f3 = f2;
            if ((1572864 & i2) == 0) {
                fVar2 = fVar;
                if (i0Var.i(fVar2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i4 |= i9;
            } else {
                fVar2 = fVar;
            }
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i10 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i11 != 0) {
                        z0Var2 = i0.b;
                    }
                    if ((i3 & 4) != 0) {
                        jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                    }
                    if ((i3 & 8) != 0) {
                        jB = d0.b(jG, i0Var);
                    }
                    if (i5 != 0) {
                        c0Var2 = null;
                    }
                    if (i7 != 0) {
                        qVar4 = qVar3;
                        f5 = 0.0f;
                        z0Var4 = z0Var2;
                        j6 = jG;
                        c0Var4 = c0Var2;
                    } else {
                        qVar4 = qVar3;
                        z0Var4 = z0Var2;
                        j6 = jG;
                        c0Var4 = c0Var2;
                        f5 = f3;
                    }
                } else {
                    if (i10 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i11 != 0) {
                        z0Var2 = i0.b;
                    }
                    if ((i3 & 4) != 0) {
                        jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                    }
                    if ((i3 & 8) != 0) {
                        jB = d0.b(jG, i0Var);
                    }
                    if (i5 != 0) {
                        c0Var2 = null;
                    }
                    if (i7 != 0) {
                        qVar4 = qVar3;
                        f5 = 0.0f;
                        z0Var4 = z0Var2;
                        j6 = jG;
                        c0Var4 = c0Var2;
                    } else {
                        qVar4 = qVar3;
                        z0Var4 = z0Var2;
                        j6 = jG;
                        c0Var4 = c0Var2;
                        f5 = f3;
                    }
                }
                i0Var.t();
                androidx.compose.runtime.x xVar7 = e1.b;
                final float f12 = ((androidx.compose.ui.unit.g) i0Var.k(xVar7)).f8729a + f5;
                final androidx.compose.runtime.internal.f fVar9 = fVar2;
                androidx.compose.runtime.j.b(new w1[]{androidx.compose.material.i0.f5646a.a(new androidx.compose.ui.graphics.a0(jB)), xVar7.a(new androidx.compose.ui.unit.g(f12))}, androidx.compose.runtime.internal.g.d(-2004281689, new Function2() { // from class: androidx.compose.material.y3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                        if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                            androidx.compose.ui.q qVarF0 = kotlin.jvm.internal.u.f0(qVar4, z0Var4, kotlin.jvm.internal.u.g0(j6, (o0) i0Var2.k(e1.f5543a), f12, i0Var2), c0Var4, f5);
                            Object objU = i0Var2.U();
                            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                            if (objU == w0Var) {
                                objU = new androidx.compose.foundation.text.v0(9);
                                i0Var2.t0(objU);
                            }
                            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarF0, false, (Function1) objU);
                            Unit unit = Unit.f87273a;
                            Object objU2 = i0Var2.U();
                            if (objU2 == w0Var) {
                                objU2 = c4.f5499a;
                                i0Var2.t0(objU2);
                            }
                            androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarB, unit, (PointerInputEventHandler) objU2);
                            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
                            int iJ = androidx.compose.runtime.t.j(i0Var2);
                            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarA);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function0 = androidx.compose.ui.node.f.b;
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function0);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                            Function2 function2 = androidx.compose.ui.node.f.f7800j;
                            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                                defpackage.w.A(iJ, i0Var2, iJ, function2);
                            }
                            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                            defpackage.w.B(0, fVar9, i0Var2, true);
                        } else {
                            i0Var2.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 56);
                j5 = jB;
                qVar2 = qVar4;
                z0Var3 = z0Var4;
                j4 = j6;
                c0Var3 = c0Var4;
                f4 = f5;
            } else {
                i0Var.c0();
                qVar2 = qVar;
                z0Var3 = z0Var2;
                j4 = jG;
                j5 = jB;
                c0Var3 = c0Var2;
                f4 = f3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.z3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        kotlin.jvm.internal.u.b(qVar2, z0Var3, j4, j5, c0Var3, f4, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 24576;
        c0Var2 = c0Var;
        i7 = i3 & 32;
        if (i7 != 0) {
            if ((196608 & i2) == 0) {
                f3 = f2;
                if (i0Var.d(f3)) {
                    i8 = 131072;
                } else {
                    i8 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i8;
            }
            if ((1572864 & i2) == 0) {
                fVar2 = fVar;
                if (i0Var.i(fVar2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i4 |= i9;
            } else {
                fVar2 = fVar;
            }
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i10 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i11 != 0) {
                        z0Var2 = i0.b;
                    }
                    if ((i3 & 4) != 0) {
                        jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                    }
                    if ((i3 & 8) != 0) {
                        jB = d0.b(jG, i0Var);
                    }
                    if (i5 != 0) {
                        c0Var2 = null;
                    }
                    if (i7 != 0) {
                        qVar4 = qVar3;
                        f5 = 0.0f;
                        z0Var4 = z0Var2;
                        j6 = jG;
                        c0Var4 = c0Var2;
                    } else {
                        qVar4 = qVar3;
                        z0Var4 = z0Var2;
                        j6 = jG;
                        c0Var4 = c0Var2;
                        f5 = f3;
                    }
                } else {
                    if (i10 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if (i11 != 0) {
                        z0Var2 = i0.b;
                    }
                    if ((i3 & 4) != 0) {
                        jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                    }
                    if ((i3 & 8) != 0) {
                        jB = d0.b(jG, i0Var);
                    }
                    if (i5 != 0) {
                        c0Var2 = null;
                    }
                    if (i7 != 0) {
                        qVar4 = qVar3;
                        f5 = 0.0f;
                        z0Var4 = z0Var2;
                        j6 = jG;
                        c0Var4 = c0Var2;
                    } else {
                        qVar4 = qVar3;
                        z0Var4 = z0Var2;
                        j6 = jG;
                        c0Var4 = c0Var2;
                        f5 = f3;
                    }
                }
                i0Var.t();
                androidx.compose.runtime.x xVar8 = e1.b;
                final float f13 = ((androidx.compose.ui.unit.g) i0Var.k(xVar8)).f8729a + f5;
                final androidx.compose.runtime.internal.f fVar10 = fVar2;
                androidx.compose.runtime.j.b(new w1[]{androidx.compose.material.i0.f5646a.a(new androidx.compose.ui.graphics.a0(jB)), xVar8.a(new androidx.compose.ui.unit.g(f13))}, androidx.compose.runtime.internal.g.d(-2004281689, new Function2() { // from class: androidx.compose.material.y3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                        if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                            androidx.compose.ui.q qVarF0 = kotlin.jvm.internal.u.f0(qVar4, z0Var4, kotlin.jvm.internal.u.g0(j6, (o0) i0Var2.k(e1.f5543a), f13, i0Var2), c0Var4, f5);
                            Object objU = i0Var2.U();
                            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                            if (objU == w0Var) {
                                objU = new androidx.compose.foundation.text.v0(9);
                                i0Var2.t0(objU);
                            }
                            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarF0, false, (Function1) objU);
                            Unit unit = Unit.f87273a;
                            Object objU2 = i0Var2.U();
                            if (objU2 == w0Var) {
                                objU2 = c4.f5499a;
                                i0Var2.t0(objU2);
                            }
                            androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarB, unit, (PointerInputEventHandler) objU2);
                            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
                            int iJ = androidx.compose.runtime.t.j(i0Var2);
                            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarA);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function0 = androidx.compose.ui.node.f.b;
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function0);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                            Function2 function2 = androidx.compose.ui.node.f.f7800j;
                            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                                defpackage.w.A(iJ, i0Var2, iJ, function2);
                            }
                            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                            defpackage.w.B(0, fVar10, i0Var2, true);
                        } else {
                            i0Var2.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 56);
                j5 = jB;
                qVar2 = qVar4;
                z0Var3 = z0Var4;
                j4 = j6;
                c0Var3 = c0Var4;
                f4 = f5;
            } else {
                i0Var.c0();
                qVar2 = qVar;
                z0Var3 = z0Var2;
                j4 = jG;
                j5 = jB;
                c0Var3 = c0Var2;
                f4 = f3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.z3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        kotlin.jvm.internal.u.b(qVar2, z0Var3, j4, j5, c0Var3, f4, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 196608;
        f3 = f2;
        if ((1572864 & i2) == 0) {
            fVar2 = fVar;
            if (i0Var.i(fVar2)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i4 |= i9;
        } else {
            fVar2 = fVar;
        }
        if ((i4 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            i0Var.e0();
            if ((i2 & 1) != 0) {
                if (i10 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar;
                }
                if (i11 != 0) {
                    z0Var2 = i0.b;
                }
                if ((i3 & 4) != 0) {
                    jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                }
                if ((i3 & 8) != 0) {
                    jB = d0.b(jG, i0Var);
                }
                if (i5 != 0) {
                    c0Var2 = null;
                }
                if (i7 != 0) {
                    qVar4 = qVar3;
                    f5 = 0.0f;
                    z0Var4 = z0Var2;
                    j6 = jG;
                    c0Var4 = c0Var2;
                } else {
                    qVar4 = qVar3;
                    z0Var4 = z0Var2;
                    j6 = jG;
                    c0Var4 = c0Var2;
                    f5 = f3;
                }
            } else {
                if (i10 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar;
                }
                if (i11 != 0) {
                    z0Var2 = i0.b;
                }
                if ((i3 & 4) != 0) {
                    jG = ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g();
                }
                if ((i3 & 8) != 0) {
                    jB = d0.b(jG, i0Var);
                }
                if (i5 != 0) {
                    c0Var2 = null;
                }
                if (i7 != 0) {
                    qVar4 = qVar3;
                    f5 = 0.0f;
                    z0Var4 = z0Var2;
                    j6 = jG;
                    c0Var4 = c0Var2;
                } else {
                    qVar4 = qVar3;
                    z0Var4 = z0Var2;
                    j6 = jG;
                    c0Var4 = c0Var2;
                    f5 = f3;
                }
            }
            i0Var.t();
            androidx.compose.runtime.x xVar9 = e1.b;
            final float f14 = ((androidx.compose.ui.unit.g) i0Var.k(xVar9)).f8729a + f5;
            final androidx.compose.runtime.internal.f fVar11 = fVar2;
            androidx.compose.runtime.j.b(new w1[]{androidx.compose.material.i0.f5646a.a(new androidx.compose.ui.graphics.a0(jB)), xVar9.a(new androidx.compose.ui.unit.g(f14))}, androidx.compose.runtime.internal.g.d(-2004281689, new Function2() { // from class: androidx.compose.material.y3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        androidx.compose.ui.q qVarF0 = kotlin.jvm.internal.u.f0(qVar4, z0Var4, kotlin.jvm.internal.u.g0(j6, (o0) i0Var2.k(e1.f5543a), f14, i0Var2), c0Var4, f5);
                        Object objU = i0Var2.U();
                        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                        if (objU == w0Var) {
                            objU = new androidx.compose.foundation.text.v0(9);
                            i0Var2.t0(objU);
                        }
                        androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarF0, false, (Function1) objU);
                        Unit unit = Unit.f87273a;
                        Object objU2 = i0Var2.U();
                        if (objU2 == w0Var) {
                            objU2 = c4.f5499a;
                            i0Var2.t0(objU2);
                        }
                        androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarB, unit, (PointerInputEventHandler) objU2);
                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
                        int iJ = androidx.compose.runtime.t.j(i0Var2);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarA);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        Function2 function2 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                            defpackage.w.A(iJ, i0Var2, iJ, function2);
                        }
                        androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                        defpackage.w.B(0, fVar11, i0Var2, true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 56);
            j5 = jB;
            qVar2 = qVar4;
            z0Var3 = z0Var4;
            j4 = j6;
            c0Var3 = c0Var4;
            f4 = f5;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            z0Var3 = z0Var2;
            j4 = jG;
            j5 = jB;
            c0Var3 = c0Var2;
            f4 = f3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.z3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    kotlin.jvm.internal.u.b(qVar2, z0Var3, j4, j5, c0Var3, f4, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b0(Spannable spannable, long j2, int i2, int i3) {
        if (j2 != 16) {
            spannable.setSpan(new ForegroundColorSpan(i0.o(j2)), i2, i3, 33);
        }
    }

    public static final void c(final Function0 function0, final androidx.compose.ui.q qVar, final boolean z, final z0 z0Var, final long j2, final long j3, final c0 c0Var, final float f2, final androidx.compose.foundation.interaction.l lVar, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        androidx.compose.ui.q qVar2;
        boolean z2;
        androidx.compose.foundation.interaction.l lVar2;
        androidx.compose.runtime.internal.f fVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2141308794);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            qVar2 = qVar;
            i3 |= i0Var.g(qVar2) ? 32 : 16;
        } else {
            qVar2 = qVar;
        }
        if ((i2 & 384) == 0) {
            z2 = z;
            i3 |= i0Var.h(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(z0Var) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.f(j2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.f(j3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.g(c0Var) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= i0Var.d(f2) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            lVar2 = lVar;
            i3 |= i0Var.g(lVar2) ? 67108864 : 33554432;
        } else {
            lVar2 = lVar;
        }
        if ((805306368 & i2) == 0) {
            fVar2 = fVar;
            i3 |= i0Var.i(fVar2) ? 536870912 : 268435456;
        } else {
            fVar2 = fVar;
        }
        if (i0Var.Z(i3 & 1, (306783379 & i3) != 306783378)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            androidx.compose.runtime.x xVar = e1.b;
            final float f3 = ((androidx.compose.ui.unit.g) i0Var.k(xVar)).f8729a + f2;
            final boolean z3 = z2;
            final androidx.compose.foundation.interaction.l lVar3 = lVar2;
            final androidx.compose.runtime.internal.f fVar3 = fVar2;
            final androidx.compose.ui.q qVar3 = qVar2;
            androidx.compose.runtime.j.b(new w1[]{androidx.compose.material.i0.f5646a.a(new androidx.compose.ui.graphics.a0(j3)), xVar.a(new androidx.compose.ui.unit.g(f3))}, androidx.compose.runtime.internal.g.d(-1766606150, new Function2() { // from class: androidx.compose.material.a4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        androidx.compose.runtime.z2 z2Var = m1.f5744a;
                        androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(kotlin.jvm.internal.u.f0(qVar3.then(r1.b), z0Var, kotlin.jvm.internal.u.g0(j2, (o0) i0Var2.k(e1.f5543a), f3, i0Var2), c0Var, f2), lVar3, y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 7, 0L, false), z3, null, null, function0, 24);
                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
                        int iJ = androidx.compose.runtime.t.j(i0Var2);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarI);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function1 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        Function2 function2 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                            defpackage.w.A(iJ, i0Var2, iJ, function2);
                        }
                        androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                        defpackage.w.B(0, fVar3, i0Var2, true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 56);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.b4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    kotlin.jvm.internal.u.c(function0, qVar, z, z0Var, j2, j3, c0Var, f2, lVar, fVar, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c0(Spannable spannable, long j2, androidx.compose.ui.unit.d dVar, int i2, int i3) {
        long jB = androidx.compose.ui.unit.o.b(j2);
        if (androidx.compose.ui.unit.p.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(kotlin.math.c.b(dVar.U(j2)), false), i2, i3, 33);
        } else if (androidx.compose.ui.unit.p.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(androidx.compose.ui.unit.o.c(j2)), i2, i3, 33);
        }
    }

    public static final ExecutorService d(boolean z) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new androidx.work.c(z));
        executorServiceNewFixedThreadPool.getClass();
        return executorServiceNewFixedThreadPool;
    }

    public static void d0(RecyclerView recyclerView, in.swiggy.android.commonsui.recyclerview.adapters.a aVar, Collection collection) {
        recyclerView.getContext().getClass();
        Context context = recyclerView.getContext();
        context.getClass();
        ConnectionQuality connectionQualityC = com.bumptech.glide.manager.q.d().c(context);
        if (connectionQualityC == null) {
            return;
        }
        int i2 = in.swiggy.android.commonsui.glide.preload.a.f32266a[connectionQualityC.ordinal()];
    }

    public static void e0(RecyclerView recyclerView, BusinessLine businessLine) {
        in.swiggy.android.commonsui.rv.h hVar;
        ComponentCallbacks2 componentCallbacks2Q = com.facebook.appevents.internal.e.q(recyclerView.getContext());
        if (!(componentCallbacks2Q instanceof in.swiggy.android.commonsui.bindingadapters.interfaces.a)) {
            in.swiggy.android.commons.utils.w.d("Activity does not implement HasViewPool. Please implement for viewpool optimisation");
            return;
        }
        in.swiggy.android.commonsui.rv.b bVarL0 = ((in.swiggy.android.commonsui.bindingadapters.interfaces.a) componentCallbacks2Q).l0();
        int i2 = businessLine == null ? -1 : in.swiggy.android.commonsui.rv.a.f32339a[businessLine.ordinal()];
        if (i2 == 1) {
            hVar = (in.swiggy.android.commonsui.rv.h) bVarL0.f32340a.getF87262a();
        } else if (i2 == 2) {
            hVar = (in.swiggy.android.commonsui.rv.h) bVarL0.b.getF87262a();
        } else if (i2 != 3) {
            hVar = i2 != 4 ? (in.swiggy.android.commonsui.rv.h) bVarL0.f32343e.getF87262a() : (in.swiggy.android.commonsui.rv.h) bVarL0.f32342d.getF87262a();
        } else {
            hVar = (in.swiggy.android.commonsui.rv.h) bVarL0.f32341c.getF87262a();
        }
        recyclerView.setRecycledViewPool(hVar);
    }

    public static final void f(ViewGroup viewGroup, boolean z, boolean z2) {
        viewGroup.getClass();
        in.swiggy.dls.componentkit.bindingadapter.d dVar = new in.swiggy.dls.componentkit.bindingadapter.d(viewGroup, z, z2);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i2 = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        int i3 = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
        ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        int i4 = marginLayoutParams3 != null ? marginLayoutParams3.rightMargin : 0;
        ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        j0 j0Var = new j0(9, dVar, new in.swiggy.dls.componentkit.bindingadapter.a(i2, i3, i4, marginLayoutParams4 != null ? marginLayoutParams4.bottomMargin : 0));
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(viewGroup, j0Var);
        Y(viewGroup);
    }

    public static final androidx.compose.ui.q f0(androidx.compose.ui.q qVar, z0 z0Var, long j2, c0 c0Var, float f2) {
        androidx.compose.ui.q qVarE = androidx.compose.ui.draw.n.e(qVar, f2, z0Var, false, 0L, 0L, 24);
        androidx.compose.ui.q qVarG = androidx.compose.ui.n.b;
        if (c0Var != null) {
            qVarG = androidx.compose.foundation.p.g(qVarG, c0Var.f2969a, c0Var.b, z0Var);
        }
        return androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.d(qVarE.then(qVarG), j2, z0Var), z0Var);
    }

    public static final void g(View view, boolean z, boolean z2) {
        view.getClass();
        v(view, new in.swiggy.dls.componentkit.bindingadapter.b(0, z, z2));
    }

    public static final long g0(long j2, androidx.compose.material.o0 o0Var, float f2, androidx.compose.runtime.i0 i0Var) {
        if (!androidx.compose.ui.graphics.a0.d(j2, ((androidx.compose.material.c0) i0Var.k(d0.f5512a)).g()) || o0Var == null) {
            i0Var.j0(-1124546347);
            i0Var.s(false);
            return j2;
        }
        i0Var.j0(-1124614454);
        long jA = androidx.compose.material.o0.a(f2, 0, j2, i0Var);
        i0Var.s(false);
        return jA;
    }

    public static final void h(ViewGroup viewGroup, boolean z, boolean z2, boolean z3) {
        viewGroup.getClass();
        j0 j0Var = new j0(10, new in.swiggy.dls.componentkit.bindingadapter.c(viewGroup, z, z2, z3), new in.swiggy.dls.componentkit.bindingadapter.a(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), viewGroup.getPaddingBottom()));
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(viewGroup, j0Var);
        Y(viewGroup);
    }

    public static void h0(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(defpackage.w.m(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        Intrinsics.h(classCastException, u.class.getName());
        throw classCastException;
    }

    public static Collection i(Object obj) {
        if ((obj instanceof kotlin.jvm.internal.markers.a) && !(obj instanceof kotlin.jvm.internal.markers.b)) {
            h0(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e2) {
            Intrinsics.h(e2, u.class.getName());
            throw e2;
        }
    }

    public static final long i0(CardThemeColor cardThemeColor, androidx.compose.runtime.m mVar) {
        long jD;
        cardThemeColor.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.j0(1406195084);
        switch (in.swiggy.android.dls.cardcontainer.c.f44046a[cardThemeColor.ordinal()]) {
            case 1:
                i0Var.j0(-1561218157);
                i0Var.j0(468356887);
                jD = com.airbnb.lottie.compose.a.D(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                break;
            case 2:
                i0Var.j0(-1561216010);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar.X();
                i0Var.s(false);
                break;
            case 3:
                i0Var.j0(-1561213868);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar2.k();
                i0Var.s(false);
                break;
            case 4:
                i0Var.j0(-1561211788);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar3.F0();
                i0Var.s(false);
                break;
            case 5:
                i0Var.j0(-1561209379);
                i0Var.j0(468356887);
                jD = com.airbnb.lottie.compose.a.a(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                break;
            case 6:
                i0Var.j0(-1561206625);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar4.r0();
                i0Var.s(false);
                break;
            case 7:
                i0Var.j0(-1561203777);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar5.B();
                i0Var.s(false);
                break;
            case 8:
                i0Var.j0(-1561201028);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar6.j();
                i0Var.s(false);
                break;
            case 9:
                i0Var.j0(-1561198405);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar7.f();
                i0Var.s(false);
                break;
            case 10:
                i0Var.j0(-1561195813);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar8 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar8.M1();
                i0Var.s(false);
                break;
            case 11:
                i0Var.j0(-1561193549);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar9 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar9.w1();
                i0Var.s(false);
                break;
            case 12:
                i0Var.j0(-1561191467);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar10 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar10.T1();
                i0Var.s(false);
                break;
            case 13:
                i0Var.j0(-1561188830);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar11 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar11.j0();
                i0Var.s(false);
                break;
            case 14:
                i0Var.j0(-1561185823);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar12 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar12.X0();
                i0Var.s(false);
                break;
            case 15:
                i0Var.j0(-1561182979);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar13 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar13.C1();
                i0Var.s(false);
                break;
            case 16:
                i0Var.j0(-1561180135);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar14 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar14.h0();
                i0Var.s(false);
                break;
            case 17:
                i0Var.j0(-1561177473);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar15 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar15.M();
                i0Var.s(false);
                break;
            case 18:
                i0Var.j0(-1561174658);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar16 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar16.L();
                i0Var.s(false);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                i0Var.j0(-1561171874);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar17 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar17.A0();
                i0Var.s(false);
                break;
            case 20:
                i0Var.j0(-1561169419);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar18 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar18.N();
                i0Var.s(false);
                break;
            case 21:
                i0Var.j0(-1561166721);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar19 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar19.v();
                i0Var.s(false);
                break;
            case 22:
                i0Var.j0(-1561163614);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar20 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar20.q();
                i0Var.s(false);
                break;
            case 23:
                i0Var.j0(-1561160710);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar21 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar21.D();
                i0Var.s(false);
                break;
            case 24:
                i0Var.j0(-1561157955);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar22 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar22.O();
                i0Var.s(false);
                break;
            case 25:
                i0Var.j0(-1561155465);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar23 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar23.k0();
                i0Var.s(false);
                break;
            case 26:
                i0Var.j0(-1561153161);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar24 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar24.F1();
                i0Var.s(false);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                i0Var.j0(-1561150824);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar25 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar25.Y();
                i0Var.s(false);
                break;
            case 28:
                i0Var.j0(-1561148752);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar26 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar26.o0();
                i0Var.s(false);
                break;
            case 29:
                i0Var.j0(-1561146797);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar27 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar27.Q0();
                i0Var.s(false);
                break;
            case 30:
                i0Var.j0(-1561144650);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar28 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar28.G0();
                i0Var.s(false);
                break;
            case 31:
                i0Var.j0(-1561142311);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar29 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar29.o1();
                i0Var.s(false);
                break;
            case 32:
                i0Var.j0(-1561139813);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar30 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar30.X1();
                i0Var.s(false);
                break;
            case 33:
                i0Var.j0(-1561136957);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar31 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar31.g();
                i0Var.s(false);
                break;
            case 34:
                i0Var.j0(-1561133787);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar32 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar32.S0();
                i0Var.s(false);
                break;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                i0Var.j0(-1561130588);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar33 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar33.P0();
                i0Var.s(false);
                break;
            case 36:
                i0Var.j0(-1561127420);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar34 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar34.t();
                i0Var.s(false);
                break;
            case 37:
                i0Var.j0(-1561124121);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar35 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar35.z1();
                i0Var.s(false);
                break;
            case 38:
                i0Var.j0(-1561121288);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar36 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar36.s1();
                i0Var.s(false);
                break;
            case 39:
                i0Var.j0(-1561118657);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar37 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar37.Y0();
                i0Var.s(false);
                break;
            case 40:
                i0Var.j0(-1561115809);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar38 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar38.s();
                i0Var.s(false);
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
                i0Var.j0(-1561112830);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar39 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar39.R();
                i0Var.s(false);
                break;
            case 42:
                i0Var.j0(-1561110119);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar40 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar40.I0();
                i0Var.s(false);
                break;
            case 43:
                i0Var.j0(-1561107588);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar41 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar41.i1();
                i0Var.s(false);
                break;
            case 44:
                i0Var.j0(-1561105030);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar42 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar42.b();
                i0Var.s(false);
                break;
            case 45:
                i0Var.j0(-1561102172);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar43 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar43.d1();
                i0Var.s(false);
                break;
            case 46:
                i0Var.j0(-1561099334);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar44 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar44.e0();
                i0Var.s(false);
                break;
            case 47:
                i0Var.j0(-1561096740);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar45 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar45.b1();
                i0Var.s(false);
                break;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                i0Var.j0(-1561094019);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar46 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar46.a0();
                i0Var.s(false);
                break;
            case 49:
                i0Var.j0(-1561091201);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar47 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar47.w0();
                i0Var.s(false);
                break;
            case 50:
                i0Var.j0(-1561088446);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar48 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar48.U1();
                i0Var.s(false);
                break;
            case 51:
                i0Var.j0(-1561085532);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar49 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar49.z();
                i0Var.s(false);
                break;
            case 52:
                i0Var.j0(-1561082885);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar50 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar50.D0();
                i0Var.s(false);
                break;
            case 53:
                i0Var.j0(-1561080517);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar51 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar51.n();
                i0Var.s(false);
                break;
            case 54:
                i0Var.j0(-1561078150);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar52 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar52.t0();
                i0Var.s(false);
                break;
            case 55:
                i0Var.j0(-1561075912);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar53 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar53.G();
                i0Var.s(false);
                break;
            case 56:
                i0Var.j0(-1561073835);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar54 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar54.F();
                i0Var.s(false);
                break;
            case 57:
                i0Var.j0(-1561071818);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar55 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar55.R0();
                i0Var.s(false);
                break;
            case 58:
                i0Var.j0(-1561069638);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar56 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar56.N1();
                i0Var.s(false);
                break;
            case 59:
                i0Var.j0(-1561067301);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar57 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar57.c1();
                i0Var.s(false);
                break;
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                i0Var.j0(-1561064901);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar58 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar58.B0();
                i0Var.s(false);
                break;
            case 61:
                i0Var.j0(-1561062435);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar59 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar59.y0();
                i0Var.s(false);
                break;
            case 62:
                i0Var.j0(-1561059940);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar60 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar60.M0();
                i0Var.s(false);
                break;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                i0Var.j0(-1561057640);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar61 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar61.q1();
                i0Var.s(false);
                break;
            case 64:
                i0Var.j0(-1561055333);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar62 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar62.O0();
                i0Var.s(false);
                break;
            case 65:
                i0Var.j0(-1561052703);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar63 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar63.r1();
                i0Var.s(false);
                break;
            case 66:
                i0Var.j0(-1561050347);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar64 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar64.H1();
                i0Var.s(false);
                break;
            case 67:
                i0Var.j0(-1561048067);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar65 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar65.a1();
                i0Var.s(false);
                break;
            case 68:
                i0Var.j0(-1561045670);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar66 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar66.d0();
                i0Var.s(false);
                break;
            case 69:
                i0Var.j0(-1561043268);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar67 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar67.v0();
                i0Var.s(false);
                break;
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                i0Var.j0(-1561040936);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar68 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar68.A1();
                i0Var.s(false);
                break;
            case 71:
                i0Var.j0(-1561038699);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar69 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar69.R1();
                i0Var.s(false);
                break;
            case 72:
                i0Var.j0(-1561036687);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar70 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar70.U();
                i0Var.s(false);
                break;
            case 73:
                i0Var.j0(-1561034236);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar71 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar71.p1();
                i0Var.s(false);
                break;
            case 74:
                i0Var.j0(-1561031163);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar72 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar72.g1();
                i0Var.s(false);
                break;
            case 75:
                i0Var.j0(-1561028026);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar73 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar73.P();
                i0Var.s(false);
                break;
            case 76:
                i0Var.j0(-1561025021);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar74 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar74.K();
                i0Var.s(false);
                break;
            case 77:
                i0Var.j0(-1561022043);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar75 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar75.m();
                i0Var.s(false);
                break;
            case 78:
                i0Var.j0(-1561018905);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar76 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar76.c();
                i0Var.s(false);
                break;
            case 79:
                i0Var.j0(-1561015639);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar77 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar77.J1();
                i0Var.s(false);
                break;
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                i0Var.j0(-1561013026);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar78 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar78.L1();
                i0Var.s(false);
                break;
            case 81:
                i0Var.j0(-1561009946);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar79 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar79.g0();
                i0Var.s(false);
                break;
            case 82:
                i0Var.j0(-1561006717);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar80 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar80.i();
                i0Var.s(false);
                break;
            case 83:
                i0Var.j0(-1561003614);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar81 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar81.n1();
                i0Var.s(false);
                break;
            case 84:
                i0Var.j0(-1561000542);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar82 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar82.Q();
                i0Var.s(false);
                break;
            case 85:
                i0Var.j0(-1560997666);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar83 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar83.l1();
                i0Var.s(false);
                break;
            case 86:
                i0Var.j0(-1560994848);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar84 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar84.Z();
                i0Var.s(false);
                break;
            case 87:
                i0Var.j0(-1560992035);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar85 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar85.S1();
                i0Var.s(false);
                break;
            case 88:
                i0Var.j0(-1560989084);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar86 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar86.S();
                i0Var.s(false);
                break;
            case 89:
                i0Var.j0(-1560986146);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar87 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar87.O1();
                i0Var.s(false);
                break;
            case 90:
                i0Var.j0(-1560983394);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar88 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar88.p();
                i0Var.s(false);
                break;
            case 91:
                i0Var.j0(-1560980610);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar89 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar89.z0();
                i0Var.s(false);
                break;
            case 92:
                i0Var.j0(-1560977990);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar90 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar90.m1();
                i0Var.s(false);
                break;
            case 93:
                i0Var.j0(-1560975494);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar91 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar91.x1();
                i0Var.s(false);
                break;
            case 94:
                i0Var.j0(-1560972768);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar92 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar92.Y1();
                i0Var.s(false);
                break;
            case 95:
                i0Var.j0(-1560969790);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar93 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar93.d();
                i0Var.s(false);
                break;
            case 96:
                i0Var.j0(-1560966783);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar94 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar94.e1();
                i0Var.s(false);
                break;
            case 97:
                i0Var.j0(-1560963775);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar95 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar95.r();
                i0Var.s(false);
                break;
            case 98:
                i0Var.j0(-1560960569);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar96 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar96.s0();
                i0Var.s(false);
                break;
            case 99:
                i0Var.j0(-1560957731);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar97 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar97.T0();
                i0Var.s(false);
                break;
            case 100:
                i0Var.j0(-1560955367);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar98 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar98.o();
                i0Var.s(false);
                break;
            case 101:
                i0Var.j0(-1560953061);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar99 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar99.K1();
                i0Var.s(false);
                break;
            case 102:
                i0Var.j0(-1560950107);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar100 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar100.D1();
                i0Var.s(false);
                break;
            case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                i0Var.j0(-1560947363);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar101 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar101.v1();
                i0Var.s(false);
                break;
            case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                i0Var.j0(-1560944900);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar102 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar102.V1();
                i0Var.s(false);
                break;
            case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                i0Var.j0(-1560942305);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar103 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar103.A();
                i0Var.s(false);
                break;
            case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                i0Var.j0(-1560939551);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar104 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar104.J0();
                i0Var.s(false);
                break;
            case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                i0Var.j0(-1560936668);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar105 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar105.E1();
                i0Var.s(false);
                break;
            case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                i0Var.j0(-1560933626);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar106 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar106.c0();
                i0Var.s(false);
                break;
            case 109:
                i0Var.j0(-1560930852);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar107 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar107.N0();
                i0Var.s(false);
                break;
            case 110:
                i0Var.j0(-1560928190);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar108 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar108.Z0();
                i0Var.s(false);
                break;
            case 111:
                i0Var.j0(-1560925179);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar109 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar109.h1();
                i0Var.s(false);
                break;
            case 112:
                i0Var.j0(-1560922469);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar110 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar110.f1();
                i0Var.s(false);
                break;
            case 113:
                i0Var.j0(-1560919741);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar111 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar111.y();
                i0Var.s(false);
                break;
            case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                i0Var.j0(-1560916732);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar112 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar112.n0();
                i0Var.s(false);
                break;
            case 115:
                i0Var.j0(-1560913593);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar113 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar113.y1();
                i0Var.s(false);
                break;
            case 116:
                i0Var.j0(-1560910262);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar114 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar114.P1();
                i0Var.s(false);
                break;
            case 117:
                i0Var.j0(-1560906937);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar115 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar115.u();
                i0Var.s(false);
                break;
            case 118:
                i0Var.j0(-1560903738);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar116 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar116.B1();
                i0Var.s(false);
                break;
            case 119:
                i0Var.j0(-1560900570);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar117 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar117.x0();
                i0Var.s(false);
                break;
            case 120:
                i0Var.j0(-1560897270);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar118 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar118.e();
                i0Var.s(false);
                break;
            case 121:
                i0Var.j0(-1560893945);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar119 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar119.f0();
                i0Var.s(false);
                break;
            case ModuleDescriptor.MODULE_VERSION /* 122 */:
                i0Var.j0(-1560890746);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar120 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar120.b0();
                i0Var.s(false);
                break;
            case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                i0Var.j0(-1560887578);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar121 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar121.G1();
                i0Var.s(false);
                break;
            case 124:
                i0Var.j0(-1560884706);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar122 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar122.H0();
                i0Var.s(false);
                break;
            case 125:
                i0Var.j0(-1560882082);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar123 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar123.l0();
                i0Var.s(false);
                break;
            case 126:
                i0Var.j0(-1560879524);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar124 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar124.q0();
                i0Var.s(false);
                break;
            case 127:
                i0Var.j0(-1560877028);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar125 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar125.u0();
                i0Var.s(false);
                break;
            case 128:
                i0Var.j0(-1560874532);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar126 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar126.W0();
                i0Var.s(false);
                break;
            case 129:
                i0Var.j0(-1560871871);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar127 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar127.E0();
                i0Var.s(false);
                break;
            case 130:
                i0Var.j0(-1560869055);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar128 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar128.m0();
                i0Var.s(false);
                break;
            case 131:
                i0Var.j0(-1560866239);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar129 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar129.t1();
                i0Var.s(false);
                break;
            case 132:
                i0Var.j0(-1560863226);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar130 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar130.E();
                i0Var.s(false);
                break;
            case 133:
                i0Var.j0(-1560860452);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar131 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar131.p0();
                i0Var.s(false);
                break;
            case 134:
                i0Var.j0(-1560858021);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar132 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar132.V();
                i0Var.s(false);
                break;
            case 135:
                i0Var.j0(-1560855588);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar133 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jD = wVar133.i0();
                i0Var.s(false);
                break;
            default:
                throw defpackage.w.y(-1561208953, i0Var, false);
        }
        i0Var.s(false);
        return jD;
    }

    public static List j(Object obj) {
        if ((obj instanceof kotlin.jvm.internal.markers.a) && !(obj instanceof kotlin.jvm.internal.markers.c)) {
            h0(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e2) {
            Intrinsics.h(e2, u.class.getName());
            throw e2;
        }
    }

    public static final int j0(ThemeType themeType) {
        themeType.getClass();
        switch (in.swiggy.android.dls.theme.b.f45230a[themeType.ordinal()]) {
            case 1:
                return in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
            case 2:
                return in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
            case 3:
                return in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
            case 4:
                return in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Pop;
            case 5:
                return in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
            case 6:
                return in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Dark;
            case 7:
                return in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing;
            case 8:
                return in.swiggy.android.dls.q.Theme_Swiggy_Storefront_GiftingLight;
            case 9:
                return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_DigitalMenu_BrandBlue;
            case 10:
                return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_DigitalMenu_BrandGreen;
            case 11:
                return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_DigitalMenu_BrandOrange;
            case 12:
                return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_DigitalMenu_BrandBlack;
            case 13:
                return in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Gourmet_Dark;
            case 14:
                return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
            case 15:
                return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
            case 16:
                return in.swiggy.android.dls.q.Theme_Swiggy_Storefront_AIP;
            case 17:
                return in.swiggy.android.dls.q.Theme_Swiggy_Storefront_FoodGenAI_Light;
            default:
                androidx.work.impl.model.p.j();
                return 0;
        }
    }

    public static Map k(Object obj) {
        if ((obj instanceof kotlin.jvm.internal.markers.a) && !(obj instanceof kotlin.jvm.internal.markers.e)) {
            h0(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e2) {
            Intrinsics.h(e2, u.class.getName());
            throw e2;
        }
    }

    public static final Resources.Theme k0(ThemeType themeType, Context context) {
        themeType.getClass();
        context.getClass();
        if (in.swiggy.android.dls.theme.b.f45230a[themeType.ordinal()] == 1) {
            Resources.Theme theme = context.getTheme();
            theme.getClass();
            return theme;
        }
        Resources.Theme theme2 = new ContextThemeWrapper(context, j0(themeType)).getTheme();
        theme2.getClass();
        return theme2;
    }

    public static final Object l(com.google.common.util.concurrent.j jVar, kotlin.coroutines.d dVar) throws Throwable {
        try {
            if (jVar.isDone()) {
                return com.facebook.appevents.f.F(jVar);
            }
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(dVar));
            mVar.t();
            jVar.addListener(new in.swiggy.android.imshoppinglist.shoppingListV2.popup.f(6, jVar, mVar), com.google.common.util.concurrent.d.a());
            mVar.v(new b0(jVar, 13));
            Object objS = mVar.s();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objS;
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            cause.getClass();
            throw cause;
        }
    }

    public static void m(int i2, Object obj) {
        if (obj == null || H(i2, obj)) {
            return;
        }
        h0(obj, "kotlin.jvm.functions.Function" + i2);
        throw null;
    }

    public static int n(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & 255) | (bArr[i2] << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    public static void o(byte[] bArr, int[] iArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = n(bArr, i2);
            i2 += 4;
        }
    }

    public static long p(byte[] bArr, int i2) {
        int iN = n(bArr, i2);
        return (((long) n(bArr, i2 + 4)) & 4294967295L) | ((((long) iN) & 4294967295L) << 32);
    }

    public static com.moengage.core.internal.model.network.logger.j q(List list, String str, androidx.work.impl.l lVar) {
        kotlinx.serialization.json.z zVarB;
        ListBuilder listBuilderA;
        kotlinx.serialization.json.l lVarC;
        lVar.getClass();
        List<com.moengage.core.internal.model.logging.e> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        for (com.moengage.core.internal.model.logging.e eVar : list2) {
            String strA = eVar.a();
            String strC = eVar.c();
            String strC2 = eVar.b().c();
            String str2 = null;
            if (eVar.b().b().isEmpty()) {
                listBuilderA = null;
            } else {
                ListBuilder listBuilderB = kotlin.collections.z.b();
                for (com.moengage.core.internal.model.logging.d dVar : eVar.b().b()) {
                    String strA2 = dVar.a();
                    String strB = dVar.b();
                    kotlinx.serialization.json.r rVar = com.moengage.core.internal.utils.g.f24609a;
                    try {
                        lVarC = (kotlin.text.x.x(strB, "{", false) && kotlin.text.x.p(strB, "}", false)) ? kotlinx.serialization.json.b.f88604d.e(strB) : (kotlin.text.x.x(strB, "[", false) && kotlin.text.x.p(strB, "]", false)) ? kotlinx.serialization.json.b.f88604d.e(strB) : kotlinx.serialization.json.m.c(strB);
                    } catch (Throwable unused) {
                        lVarC = kotlinx.serialization.json.m.c(strB.toString());
                    }
                    listBuilderB.add(kotlin.collections.o0.b(new Pair(strA2, lVarC)));
                }
                listBuilderA = kotlin.collections.z.a(listBuilderB);
            }
            String strA3 = eVar.b().a();
            if (strA3 != null && !StringsKt.T(strA3)) {
                str2 = strA3;
            }
            arrayList.add(new com.moengage.core.internal.model.network.logger.d(strA, strC, new com.moengage.core.internal.model.network.logger.g(strC2, listBuilderA, str2)));
        }
        if (str == null) {
            zVarB = lVar.b();
        } else {
            lVar.d("session-id", str);
            zVarB = lVar.b();
        }
        return new com.moengage.core.internal.model.network.logger.j(arrayList, zVarB);
    }

    public static void r(int i2, Object[] objArr) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (objArr[i3] == null) {
                com.google.gson.internal.c.s(androidx.camera.camera2.internal.l.i(i3, "at index "));
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    public static final boolean s(in.swiggy.android.analytics.gtm.c cVar, LruCache lruCache, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.analytics.gtm.e eVar, long j2, long j3, boolean z) {
        String str;
        String str2;
        boolean z2;
        cVar.getClass();
        lruCache.getClass();
        bVar.getClass();
        eVar.getClass();
        String str3 = cVar.f30020f;
        String str4 = str3 != null ? str3 : "";
        String str5 = cVar.f30021g;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = cVar.f30022h;
        if (str6 == null) {
            str6 = "";
        }
        long j4 = cVar.f30023i;
        String str7 = cVar.n;
        if (str7 == null) {
            String str8 = str6;
            str2 = "";
            str = str8;
        } else {
            str = str6;
            str2 = str7;
        }
        in.swiggy.android.analytics.gtm.a aVar = new in.swiggy.android.analytics.gtm.a(str4, str5, str, str2, j4);
        Map mapSnapshot = lruCache.snapshot();
        mapSnapshot.getClass();
        if (mapSnapshot.containsKey(aVar)) {
            Object obj = lruCache.get(aVar);
            obj.getClass();
            long j5 = cVar.f30027m - ((in.swiggy.android.analytics.gtm.c) obj).f30027m;
            HashMap map = new HashMap();
            if (j5 < j3) {
                z2 = false;
                if (!Intrinsics.e(str3, "food-page") && !Intrinsics.e(str3, "collection")) {
                    str3.getClass();
                    if (!StringsKt.K(str3, "landing-page", false)) {
                        z2 = true;
                    } else if (Intrinsics.e(cVar.f30019e, "impression")) {
                        map.put("duplicate_event_blocked", String.valueOf(z));
                    } else {
                        z2 = true;
                    }
                } else if (Intrinsics.e(cVar.f30019e, "impression")) {
                    map.put("duplicate_event_blocked", String.valueOf(z));
                } else {
                    z2 = true;
                }
            } else {
                z2 = true;
            }
            if (j5 < j2) {
                Map mapA = eVar.a(cVar);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((LinkedHashMap) mapA).entrySet()) {
                    if (entry.getValue() != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                ArrayList arrayList = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    arrayList.add(new Pair(entry2.getKey(), String.valueOf(entry2.getValue())));
                }
                map.putAll(kotlin.collections.p0.n(arrayList));
                map.put("duplicate_event_on", cVar.f30021g);
                map.put("duplicate_event_time_diff", Long.valueOf(j5));
                map.put("duplicate_event_stack_trace", kotlin.e.b(new Exception()));
                bVar.a("duplicate_event", map);
            }
        } else {
            z2 = true;
        }
        lruCache.put(aVar, cVar);
        if (z) {
            return z2;
        }
        return true;
    }

    public static int t(int i2, int i3, int i4) {
        if (i2 < i3) {
            return i3;
        }
        return i2 > i4 ? i4 : i2;
    }

    public static int u(int i2, int i3) {
        return androidx.core.graphics.b.e(i2, (Color.alpha(i2) * i3) / 255);
    }

    public static final void v(View view, kotlin.jvm.functions.c cVar) {
        view.getClass();
        j0 j0Var = new j0(8, cVar, new in.swiggy.dls.componentkit.bindingadapter.a(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom()));
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(view, j0Var);
        Y(view);
    }

    public static final void w(kotlinx.serialization.json.b bVar, kotlinx.serialization.json.internal.t tVar, kotlinx.serialization.h hVar, Object obj) {
        hVar.getClass();
        WriteMode writeMode = WriteMode.OBJ;
        kotlinx.serialization.json.p[] pVarArr = new kotlinx.serialization.json.p[WriteMode.getEntries().size()];
        writeMode.getClass();
        new kotlinx.serialization.json.internal.y(bVar.f88605a.f88624c ? new kotlinx.serialization.json.internal.h(tVar, bVar) : new g0(tVar), bVar, writeMode, pVarArr).e(hVar, obj);
    }

    public static kotlinx.coroutines.guava.b x(kotlinx.coroutines.d0 d0Var, Function2 function2) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f87364a;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        if (coroutineStart.isLazy()) {
            coil.request.f.h(coroutineStart, " start is not supported");
            return null;
        }
        kotlinx.coroutines.guava.c cVar = new kotlinx.coroutines.guava.c(kotlinx.coroutines.x.b(d0Var, emptyCoroutineContext));
        coroutineStart.invoke(function2, cVar, cVar);
        return cVar.f88093d;
    }

    public static int y(View view, int i2) {
        return com.facebook.appevents.cloudbridge.c.U(view.getContext(), i2, view.getClass().getCanonicalName());
    }

    public static void z(Context context) {
        context.getClass();
        if (BoltsMeasurementEventListener.a() != null) {
            BoltsMeasurementEventListener.a();
            return;
        }
        BoltsMeasurementEventListener boltsMeasurementEventListener = new BoltsMeasurementEventListener(context);
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (!set.contains(BoltsMeasurementEventListener.class)) {
            try {
                if (!set.contains(boltsMeasurementEventListener)) {
                    try {
                        androidx.localbroadcastmanager.content.c cVarA = androidx.localbroadcastmanager.content.c.a(boltsMeasurementEventListener.f16262a);
                        cVarA.getClass();
                        cVarA.b(boltsMeasurementEventListener, new IntentFilter("com.parse.bolts.measurement_event"));
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, boltsMeasurementEventListener);
                    }
                }
            } catch (Throwable th2) {
                com.facebook.internal.instrument.crashshield.a.a(th2, BoltsMeasurementEventListener.class);
            }
        }
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(BoltsMeasurementEventListener.class)) {
            try {
                BoltsMeasurementEventListener.b = boltsMeasurementEventListener;
            } catch (Throwable th3) {
                com.facebook.internal.instrument.crashshield.a.a(th3, BoltsMeasurementEventListener.class);
            }
        }
        BoltsMeasurementEventListener.a();
    }

    public boolean I() {
        return !(this instanceof GlideModuleConfiguration);
    }

    public void e(Context context, com.bumptech.glide.g gVar) {
    }

    public void X(Context context, com.bumptech.glide.c cVar, com.bumptech.glide.j jVar) {
    }
}
