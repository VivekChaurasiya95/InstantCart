package in.swiggy.android.tejas.im.feature.model.cartdata;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.swiggy.android.tejas.im.feature.listing.model.a;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.Comms;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.Comms$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartCoupon;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartCoupon$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItem;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItem$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartLocation;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartLocation$$serializer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b@\b\u0087\b\u0018\u0000 \u009b\u00012\u00020\u0001:\u0004\u009c\u0001\u009b\u0001B«\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0004\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0004\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)B¥\u0002\b\u0010\u0012\u0006\u0010*\u001a\u00020&\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0004\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\b\u0010\"\u001a\u0004\u0018\u00010 \u0012\b\u0010#\u001a\u0004\u0018\u00010 \u0012\b\u0010$\u001a\u0004\u0018\u00010\u0010\u0012\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0004\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b(\u0010-J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0018\u00100\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u00101J\u0018\u00102\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b2\u00101J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\b0\u0004HÆ\u0003¢\u0006\u0004\b3\u00101J\u0010\u00104\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b6\u00107J\u0018\u00108\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b8\u00101J\u0010\u00109\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b;\u0010:J\u0012\u0010<\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b<\u0010=J\u0012\u0010>\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b>\u0010?J\u0012\u0010@\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b@\u0010:J\u0012\u0010A\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bA\u0010:J\u0012\u0010B\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bB\u0010:J\u0012\u0010C\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\bC\u0010DJ\u0012\u0010E\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\bE\u0010FJ\u0018\u0010G\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bG\u00101J\u0012\u0010H\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0004\bH\u0010IJ\u0012\u0010J\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0004\bJ\u0010IJ\u0012\u0010K\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0004\bK\u0010IJ\u0012\u0010L\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bL\u0010:J\u0018\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bM\u00101J\u0012\u0010N\u001a\u0004\u0018\u00010&HÆ\u0003¢\u0006\u0004\bN\u0010OJ¾\u0002\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00042\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00042\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&HÆ\u0001¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\bR\u0010:J\u0010\u0010S\u001a\u00020&HÖ\u0001¢\u0006\u0004\bS\u0010TJ\u001a\u0010V\u001a\u00020 2\b\u0010U\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bV\u0010WJ'\u0010`\u001a\u00020]2\u0006\u0010X\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020Y2\u0006\u0010\\\u001a\u00020[H\u0001¢\u0006\u0004\b^\u0010_R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010a\u0012\u0004\bc\u0010d\u001a\u0004\bb\u0010/R(\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010e\u0012\u0004\bg\u0010d\u001a\u0004\bf\u00101R(\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010e\u0012\u0004\bi\u0010d\u001a\u0004\bh\u00101R&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010e\u0012\u0004\bk\u0010d\u001a\u0004\bj\u00101R \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010l\u0012\u0004\bn\u0010d\u001a\u0004\bm\u00105R\"\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010o\u0012\u0004\bq\u0010d\u001a\u0004\bp\u00107R(\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010e\u0012\u0004\bs\u0010d\u001a\u0004\br\u00101R \u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010t\u0012\u0004\bv\u0010d\u001a\u0004\bu\u0010:R \u0010\u0012\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010t\u0012\u0004\bx\u0010d\u001a\u0004\bw\u0010:R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010y\u0012\u0004\b{\u0010d\u001a\u0004\bz\u0010=R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010|\u0012\u0004\b~\u0010d\u001a\u0004\b}\u0010?R#\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0013\n\u0004\b\u0017\u0010t\u0012\u0005\b\u0080\u0001\u0010d\u001a\u0004\b\u007f\u0010:R$\u0010\u0018\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b\u0018\u0010t\u0012\u0005\b\u0082\u0001\u0010d\u001a\u0005\b\u0081\u0001\u0010:R$\u0010\u0019\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b\u0019\u0010t\u0012\u0005\b\u0084\u0001\u0010d\u001a\u0005\b\u0083\u0001\u0010:R%\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u001b\u0010\u0085\u0001\u0012\u0005\b\u0087\u0001\u0010d\u001a\u0005\b\u0086\u0001\u0010DR%\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u001d\u0010\u0088\u0001\u0012\u0005\b\u008a\u0001\u0010d\u001a\u0005\b\u0089\u0001\u0010FR*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b\u001f\u0010e\u0012\u0005\b\u008c\u0001\u0010d\u001a\u0005\b\u008b\u0001\u00101R%\u0010!\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b!\u0010\u008d\u0001\u0012\u0005\b\u008f\u0001\u0010d\u001a\u0005\b\u008e\u0001\u0010IR%\u0010\"\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\"\u0010\u008d\u0001\u0012\u0005\b\u0091\u0001\u0010d\u001a\u0005\b\u0090\u0001\u0010IR%\u0010#\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b#\u0010\u008d\u0001\u0012\u0005\b\u0093\u0001\u0010d\u001a\u0005\b\u0092\u0001\u0010IR$\u0010$\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b$\u0010t\u0012\u0005\b\u0095\u0001\u0010d\u001a\u0005\b\u0094\u0001\u0010:R*\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\b%\u0010e\u0012\u0005\b\u0097\u0001\u0010d\u001a\u0005\b\u0096\u0001\u00101R%\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b'\u0010\u0098\u0001\u0012\u0005\b\u009a\u0001\u0010d\u001a\u0005\b\u0099\u0001\u0010O¨\u0006\u009d\u0001"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill;", "bill", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/ShipmentDetail;", "shipmentDetails", "shipmentDetailsV2", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItem;", FirebaseAnalytics.Param.ITEMS, "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartLocation;", FirebaseAnalytics.Param.LOCATION, "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartCoupon;", FirebaseAnalytics.Param.COUPON, "Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartStoresInfo;", "storesInfo", "", "cartId", "type", "Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartSuperData;", "superData", "Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartMetaData;", APIConstants.PAYMENT_API_META_DATA, "addressId", "deliveryType", "slotId", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms;", "comms", "Lin/swiggy/android/tejas/im/feature/model/cartdata/PackagingInfo;", "packagingInfo", "Lin/swiggy/android/tejas/im/feature/model/cartdata/Consent;", "consents", "", "maxSaverUnlocked", "maxItemsReached", "sampleItemsMaxAdded", "unavailableErrorMsg", "preSelectedSpins", "", "totalItemCount", "<init>", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartLocation;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartCoupon;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartSuperData;Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartMetaData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms;Lin/swiggy/android/tejas/im/feature/model/cartdata/PackagingInfo;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartLocation;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartCoupon;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartSuperData;Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartMetaData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms;Lin/swiggy/android/tejas/im/feature/model/cartdata/PackagingInfo;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Lkotlinx/serialization/internal/u1;)V", "component1", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill;", "component2", "()Ljava/util/List;", "component3", "component4", "component5", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartLocation;", "component6", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartCoupon;", "component7", "component8", "()Ljava/lang/String;", "component9", "component10", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartSuperData;", "component11", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartMetaData;", "component12", "component13", "component14", "component15", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms;", "component16", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/PackagingInfo;", "component17", "component18", "()Ljava/lang/Boolean;", "component19", "component20", "component21", "component22", "component23", "()Ljava/lang/Integer;", "copy", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartLocation;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartCoupon;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartSuperData;Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartMetaData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms;Lin/swiggy/android/tejas/im/feature/model/cartdata/PackagingInfo;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill;", "getBill", "getBill$annotations", "()V", "Ljava/util/List;", "getShipmentDetails", "getShipmentDetails$annotations", "getShipmentDetailsV2", "getShipmentDetailsV2$annotations", "getItems", "getItems$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartLocation;", "getLocation", "getLocation$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartCoupon;", "getCoupon", "getCoupon$annotations", "getStoresInfo", "getStoresInfo$annotations", "Ljava/lang/String;", "getCartId", "getCartId$annotations", "getType", "getType$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartSuperData;", "getSuperData", "getSuperData$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartMetaData;", "getMetaData", "getMetaData$annotations", "getAddressId", "getAddressId$annotations", "getDeliveryType", "getDeliveryType$annotations", "getSlotId", "getSlotId$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms;", "getComms", "getComms$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/PackagingInfo;", "getPackagingInfo", "getPackagingInfo$annotations", "getConsents", "getConsents$annotations", "Ljava/lang/Boolean;", "getMaxSaverUnlocked", "getMaxSaverUnlocked$annotations", "getMaxItemsReached", "getMaxItemsReached$annotations", "getSampleItemsMaxAdded", "getSampleItemsMaxAdded$annotations", "getUnavailableErrorMsg", "getUnavailableErrorMsg$annotations", "getPreSelectedSpins", "getPreSelectedSpins$annotations", "Ljava/lang/Integer;", "getTotalItemCount", "getTotalItemCount$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class GetIMCartData {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("addressId")
    private final String addressId;

    @SerializedName("bill")
    @NotNull
    private final InstamartBill bill;

    @SerializedName("cartId")
    @NotNull
    private final String cartId;

    @SerializedName("comms")
    private final Comms comms;

    @SerializedName("consents")
    private final List<Consent> consents;

    @SerializedName(FirebaseAnalytics.Param.COUPON)
    private final InstamartCoupon coupon;

    @SerializedName("deliveryType")
    private final String deliveryType;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    @NotNull
    private final List<InstamartItem> items;

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    @NotNull
    private final InstamartLocation location;

    @SerializedName("reXMaxItemsAdded")
    private final Boolean maxItemsReached;

    @SerializedName("msUnlocked")
    private final Boolean maxSaverUnlocked;

    @SerializedName("metadata")
    private final InstamartMetaData metaData;

    @SerializedName("packagingWidget")
    private final PackagingInfo packagingInfo;

    @SerializedName("preSelectedSpins")
    private final List<String> preSelectedSpins;

    @SerializedName("sampleItemsMaxAdded")
    private final Boolean sampleItemsMaxAdded;

    @SerializedName("shipmentDetails")
    private final List<ShipmentDetail> shipmentDetails;

    @SerializedName("shipmentDetailsV2")
    private final List<ShipmentDetail> shipmentDetailsV2;

    @SerializedName("slotId")
    private final String slotId;

    @SerializedName("storesInfo")
    private final List<InstamartStoresInfo> storesInfo;

    @SerializedName("superData")
    private final InstamartSuperData superData;

    @SerializedName("totalItemCount")
    private final Integer totalItemCount;

    @SerializedName("type")
    @NotNull
    private final String type;

    @SerializedName("unavailableErrorMsg")
    private final String unavailableErrorMsg;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return GetIMCartData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(2)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(3)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(4)), null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(5)), null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(6)), null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(7)), null};
    }

    public /* synthetic */ GetIMCartData(int i2, InstamartBill instamartBill, List list, List list2, List list3, InstamartLocation instamartLocation, InstamartCoupon instamartCoupon, List list4, String str, String str2, InstamartSuperData instamartSuperData, InstamartMetaData instamartMetaData, String str3, String str4, String str5, Comms comms, PackagingInfo packagingInfo, List list5, Boolean bool, Boolean bool2, Boolean bool3, String str6, List list6, Integer num, u1 u1Var) {
        if (409 != (i2 & 409)) {
            a2.b(i2, 409, GetIMCartData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.bill = instamartBill;
        if ((i2 & 2) == 0) {
            this.shipmentDetails = null;
        } else {
            this.shipmentDetails = list;
        }
        if ((i2 & 4) == 0) {
            this.shipmentDetailsV2 = null;
        } else {
            this.shipmentDetailsV2 = list2;
        }
        this.items = list3;
        this.location = instamartLocation;
        if ((i2 & 32) == 0) {
            this.coupon = null;
        } else {
            this.coupon = instamartCoupon;
        }
        if ((i2 & 64) == 0) {
            this.storesInfo = null;
        } else {
            this.storesInfo = list4;
        }
        this.cartId = str;
        this.type = str2;
        if ((i2 & 512) == 0) {
            this.superData = null;
        } else {
            this.superData = instamartSuperData;
        }
        if ((i2 & 1024) == 0) {
            this.metaData = null;
        } else {
            this.metaData = instamartMetaData;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.addressId = null;
        } else {
            this.addressId = str3;
        }
        if ((i2 & 4096) == 0) {
            this.deliveryType = null;
        } else {
            this.deliveryType = str4;
        }
        if ((i2 & 8192) == 0) {
            this.slotId = null;
        } else {
            this.slotId = str5;
        }
        if ((i2 & 16384) == 0) {
            this.comms = null;
        } else {
            this.comms = comms;
        }
        if ((32768 & i2) == 0) {
            this.packagingInfo = null;
        } else {
            this.packagingInfo = packagingInfo;
        }
        if ((65536 & i2) == 0) {
            this.consents = null;
        } else {
            this.consents = list5;
        }
        if ((131072 & i2) == 0) {
            this.maxSaverUnlocked = null;
        } else {
            this.maxSaverUnlocked = bool;
        }
        if ((262144 & i2) == 0) {
            this.maxItemsReached = null;
        } else {
            this.maxItemsReached = bool2;
        }
        if ((524288 & i2) == 0) {
            this.sampleItemsMaxAdded = null;
        } else {
            this.sampleItemsMaxAdded = bool3;
        }
        if ((1048576 & i2) == 0) {
            this.unavailableErrorMsg = null;
        } else {
            this.unavailableErrorMsg = str6;
        }
        if ((2097152 & i2) == 0) {
            this.preSelectedSpins = null;
        } else {
            this.preSelectedSpins = list6;
        }
        if ((i2 & 4194304) == 0) {
            this.totalItemCount = null;
        } else {
            this.totalItemCount = num;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(ShipmentDetail$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(ShipmentDetail$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new e(InstamartItem$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new e(InstamartStoresInfo$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new e(Consent$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new e(z1.f88597a, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetIMCartData copy$default(GetIMCartData getIMCartData, InstamartBill instamartBill, List list, List list2, List list3, InstamartLocation instamartLocation, InstamartCoupon instamartCoupon, List list4, String str, String str2, InstamartSuperData instamartSuperData, InstamartMetaData instamartMetaData, String str3, String str4, String str5, Comms comms, PackagingInfo packagingInfo, List list5, Boolean bool, Boolean bool2, Boolean bool3, String str6, List list6, Integer num, int i2, Object obj) {
        Integer num2;
        List list7;
        InstamartBill instamartBill2 = (i2 & 1) != 0 ? getIMCartData.bill : instamartBill;
        List list8 = (i2 & 2) != 0 ? getIMCartData.shipmentDetails : list;
        List list9 = (i2 & 4) != 0 ? getIMCartData.shipmentDetailsV2 : list2;
        List list10 = (i2 & 8) != 0 ? getIMCartData.items : list3;
        InstamartLocation instamartLocation2 = (i2 & 16) != 0 ? getIMCartData.location : instamartLocation;
        InstamartCoupon instamartCoupon2 = (i2 & 32) != 0 ? getIMCartData.coupon : instamartCoupon;
        List list11 = (i2 & 64) != 0 ? getIMCartData.storesInfo : list4;
        String str7 = (i2 & 128) != 0 ? getIMCartData.cartId : str;
        String str8 = (i2 & 256) != 0 ? getIMCartData.type : str2;
        InstamartSuperData instamartSuperData2 = (i2 & 512) != 0 ? getIMCartData.superData : instamartSuperData;
        InstamartMetaData instamartMetaData2 = (i2 & 1024) != 0 ? getIMCartData.metaData : instamartMetaData;
        String str9 = (i2 & Barcode.FORMAT_PDF417) != 0 ? getIMCartData.addressId : str3;
        String str10 = (i2 & 4096) != 0 ? getIMCartData.deliveryType : str4;
        String str11 = (i2 & 8192) != 0 ? getIMCartData.slotId : str5;
        InstamartBill instamartBill3 = instamartBill2;
        Comms comms2 = (i2 & 16384) != 0 ? getIMCartData.comms : comms;
        PackagingInfo packagingInfo2 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? getIMCartData.packagingInfo : packagingInfo;
        List list12 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? getIMCartData.consents : list5;
        Boolean bool4 = (i2 & 131072) != 0 ? getIMCartData.maxSaverUnlocked : bool;
        Boolean bool5 = (i2 & 262144) != 0 ? getIMCartData.maxItemsReached : bool2;
        Boolean bool6 = (i2 & 524288) != 0 ? getIMCartData.sampleItemsMaxAdded : bool3;
        String str12 = (i2 & 1048576) != 0 ? getIMCartData.unavailableErrorMsg : str6;
        List list13 = (i2 & 2097152) != 0 ? getIMCartData.preSelectedSpins : list6;
        if ((i2 & 4194304) != 0) {
            list7 = list13;
            num2 = getIMCartData.totalItemCount;
        } else {
            num2 = num;
            list7 = list13;
        }
        return getIMCartData.copy(instamartBill3, list8, list9, list10, instamartLocation2, instamartCoupon2, list11, str7, str8, instamartSuperData2, instamartMetaData2, str9, str10, str11, comms2, packagingInfo2, list12, bool4, bool5, bool6, str12, list7, num2);
    }

    public static /* synthetic */ void getAddressId$annotations() {
    }

    public static /* synthetic */ void getBill$annotations() {
    }

    public static /* synthetic */ void getCartId$annotations() {
    }

    public static /* synthetic */ void getComms$annotations() {
    }

    public static /* synthetic */ void getConsents$annotations() {
    }

    public static /* synthetic */ void getCoupon$annotations() {
    }

    public static /* synthetic */ void getDeliveryType$annotations() {
    }

    public static /* synthetic */ void getItems$annotations() {
    }

    public static /* synthetic */ void getLocation$annotations() {
    }

    public static /* synthetic */ void getMaxItemsReached$annotations() {
    }

    public static /* synthetic */ void getMaxSaverUnlocked$annotations() {
    }

    public static /* synthetic */ void getMetaData$annotations() {
    }

    public static /* synthetic */ void getPackagingInfo$annotations() {
    }

    public static /* synthetic */ void getPreSelectedSpins$annotations() {
    }

    public static /* synthetic */ void getSampleItemsMaxAdded$annotations() {
    }

    public static /* synthetic */ void getShipmentDetails$annotations() {
    }

    public static /* synthetic */ void getShipmentDetailsV2$annotations() {
    }

    public static /* synthetic */ void getSlotId$annotations() {
    }

    public static /* synthetic */ void getStoresInfo$annotations() {
    }

    public static /* synthetic */ void getSuperData$annotations() {
    }

    public static /* synthetic */ void getTotalItemCount$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static /* synthetic */ void getUnavailableErrorMsg$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(GetIMCartData self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.C(serialDesc, 0, InstamartBill$$serializer.INSTANCE, self.bill);
        if (output.o(serialDesc) || self.shipmentDetails != null) {
            output.i(serialDesc, 1, lazyArr[1].getF87262a(), self.shipmentDetails);
        }
        if (output.o(serialDesc) || self.shipmentDetailsV2 != null) {
            output.i(serialDesc, 2, lazyArr[2].getF87262a(), self.shipmentDetailsV2);
        }
        output.C(serialDesc, 3, lazyArr[3].getF87262a(), self.items);
        output.C(serialDesc, 4, InstamartLocation$$serializer.INSTANCE, self.location);
        if (output.o(serialDesc) || self.coupon != null) {
            output.i(serialDesc, 5, InstamartCoupon$$serializer.INSTANCE, self.coupon);
        }
        if (output.o(serialDesc) || self.storesInfo != null) {
            output.i(serialDesc, 6, lazyArr[6].getF87262a(), self.storesInfo);
        }
        output.z(serialDesc, 7, self.cartId);
        output.z(serialDesc, 8, self.type);
        if (output.o(serialDesc) || self.superData != null) {
            output.i(serialDesc, 9, InstamartSuperData$$serializer.INSTANCE, self.superData);
        }
        if (output.o(serialDesc) || self.metaData != null) {
            output.i(serialDesc, 10, InstamartMetaData$$serializer.INSTANCE, self.metaData);
        }
        if (output.o(serialDesc) || self.addressId != null) {
            output.i(serialDesc, 11, z1.f88597a, self.addressId);
        }
        if (output.o(serialDesc) || self.deliveryType != null) {
            output.i(serialDesc, 12, z1.f88597a, self.deliveryType);
        }
        if (output.o(serialDesc) || self.slotId != null) {
            output.i(serialDesc, 13, z1.f88597a, self.slotId);
        }
        if (output.o(serialDesc) || self.comms != null) {
            output.i(serialDesc, 14, Comms$$serializer.INSTANCE, self.comms);
        }
        if (output.o(serialDesc) || self.packagingInfo != null) {
            output.i(serialDesc, 15, PackagingInfo$$serializer.INSTANCE, self.packagingInfo);
        }
        if (output.o(serialDesc) || self.consents != null) {
            output.i(serialDesc, 16, lazyArr[16].getF87262a(), self.consents);
        }
        if (output.o(serialDesc) || self.maxSaverUnlocked != null) {
            output.i(serialDesc, 17, h.f88527a, self.maxSaverUnlocked);
        }
        if (output.o(serialDesc) || self.maxItemsReached != null) {
            output.i(serialDesc, 18, h.f88527a, self.maxItemsReached);
        }
        if (output.o(serialDesc) || self.sampleItemsMaxAdded != null) {
            output.i(serialDesc, 19, h.f88527a, self.sampleItemsMaxAdded);
        }
        if (output.o(serialDesc) || self.unavailableErrorMsg != null) {
            output.i(serialDesc, 20, z1.f88597a, self.unavailableErrorMsg);
        }
        if (output.o(serialDesc) || self.preSelectedSpins != null) {
            output.i(serialDesc, 21, lazyArr[21].getF87262a(), self.preSelectedSpins);
        }
        if (!output.o(serialDesc) && self.totalItemCount == null) {
            return;
        }
        output.i(serialDesc, 22, o0.f88561a, self.totalItemCount);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InstamartBill getBill() {
        return this.bill;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final InstamartSuperData getSuperData() {
        return this.superData;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final InstamartMetaData getMetaData() {
        return this.metaData;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDeliveryType() {
        return this.deliveryType;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSlotId() {
        return this.slotId;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Comms getComms() {
        return this.comms;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final PackagingInfo getPackagingInfo() {
        return this.packagingInfo;
    }

    public final List<Consent> component17() {
        return this.consents;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getMaxSaverUnlocked() {
        return this.maxSaverUnlocked;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getMaxItemsReached() {
        return this.maxItemsReached;
    }

    public final List<ShipmentDetail> component2() {
        return this.shipmentDetails;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Boolean getSampleItemsMaxAdded() {
        return this.sampleItemsMaxAdded;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getUnavailableErrorMsg() {
        return this.unavailableErrorMsg;
    }

    public final List<String> component22() {
        return this.preSelectedSpins;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Integer getTotalItemCount() {
        return this.totalItemCount;
    }

    public final List<ShipmentDetail> component3() {
        return this.shipmentDetailsV2;
    }

    @NotNull
    public final List<InstamartItem> component4() {
        return this.items;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final InstamartLocation getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final InstamartCoupon getCoupon() {
        return this.coupon;
    }

    public final List<InstamartStoresInfo> component7() {
        return this.storesInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCartId() {
        return this.cartId;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final GetIMCartData copy(@NotNull InstamartBill bill, List<ShipmentDetail> shipmentDetails, List<ShipmentDetail> shipmentDetailsV2, @NotNull List<InstamartItem> items, @NotNull InstamartLocation location, InstamartCoupon coupon, List<InstamartStoresInfo> storesInfo, @NotNull String cartId, @NotNull String type, InstamartSuperData superData, InstamartMetaData metaData, String addressId, String deliveryType, String slotId, Comms comms, PackagingInfo packagingInfo, List<Consent> consents, Boolean maxSaverUnlocked, Boolean maxItemsReached, Boolean sampleItemsMaxAdded, String unavailableErrorMsg, List<String> preSelectedSpins, Integer totalItemCount) {
        bill.getClass();
        items.getClass();
        location.getClass();
        cartId.getClass();
        type.getClass();
        return new GetIMCartData(bill, shipmentDetails, shipmentDetailsV2, items, location, coupon, storesInfo, cartId, type, superData, metaData, addressId, deliveryType, slotId, comms, packagingInfo, consents, maxSaverUnlocked, maxItemsReached, sampleItemsMaxAdded, unavailableErrorMsg, preSelectedSpins, totalItemCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetIMCartData)) {
            return false;
        }
        GetIMCartData getIMCartData = (GetIMCartData) other;
        return Intrinsics.e(this.bill, getIMCartData.bill) && Intrinsics.e(this.shipmentDetails, getIMCartData.shipmentDetails) && Intrinsics.e(this.shipmentDetailsV2, getIMCartData.shipmentDetailsV2) && Intrinsics.e(this.items, getIMCartData.items) && Intrinsics.e(this.location, getIMCartData.location) && Intrinsics.e(this.coupon, getIMCartData.coupon) && Intrinsics.e(this.storesInfo, getIMCartData.storesInfo) && Intrinsics.e(this.cartId, getIMCartData.cartId) && Intrinsics.e(this.type, getIMCartData.type) && Intrinsics.e(this.superData, getIMCartData.superData) && Intrinsics.e(this.metaData, getIMCartData.metaData) && Intrinsics.e(this.addressId, getIMCartData.addressId) && Intrinsics.e(this.deliveryType, getIMCartData.deliveryType) && Intrinsics.e(this.slotId, getIMCartData.slotId) && Intrinsics.e(this.comms, getIMCartData.comms) && Intrinsics.e(this.packagingInfo, getIMCartData.packagingInfo) && Intrinsics.e(this.consents, getIMCartData.consents) && Intrinsics.e(this.maxSaverUnlocked, getIMCartData.maxSaverUnlocked) && Intrinsics.e(this.maxItemsReached, getIMCartData.maxItemsReached) && Intrinsics.e(this.sampleItemsMaxAdded, getIMCartData.sampleItemsMaxAdded) && Intrinsics.e(this.unavailableErrorMsg, getIMCartData.unavailableErrorMsg) && Intrinsics.e(this.preSelectedSpins, getIMCartData.preSelectedSpins) && Intrinsics.e(this.totalItemCount, getIMCartData.totalItemCount);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    @NotNull
    public final InstamartBill getBill() {
        return this.bill;
    }

    @NotNull
    public final String getCartId() {
        return this.cartId;
    }

    public final Comms getComms() {
        return this.comms;
    }

    public final List<Consent> getConsents() {
        return this.consents;
    }

    public final InstamartCoupon getCoupon() {
        return this.coupon;
    }

    public final String getDeliveryType() {
        return this.deliveryType;
    }

    @NotNull
    public final List<InstamartItem> getItems() {
        return this.items;
    }

    @NotNull
    public final InstamartLocation getLocation() {
        return this.location;
    }

    public final Boolean getMaxItemsReached() {
        return this.maxItemsReached;
    }

    public final Boolean getMaxSaverUnlocked() {
        return this.maxSaverUnlocked;
    }

    public final InstamartMetaData getMetaData() {
        return this.metaData;
    }

    public final PackagingInfo getPackagingInfo() {
        return this.packagingInfo;
    }

    public final List<String> getPreSelectedSpins() {
        return this.preSelectedSpins;
    }

    public final Boolean getSampleItemsMaxAdded() {
        return this.sampleItemsMaxAdded;
    }

    public final List<ShipmentDetail> getShipmentDetails() {
        return this.shipmentDetails;
    }

    public final List<ShipmentDetail> getShipmentDetailsV2() {
        return this.shipmentDetailsV2;
    }

    public final String getSlotId() {
        return this.slotId;
    }

    public final List<InstamartStoresInfo> getStoresInfo() {
        return this.storesInfo;
    }

    public final InstamartSuperData getSuperData() {
        return this.superData;
    }

    public final Integer getTotalItemCount() {
        return this.totalItemCount;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final String getUnavailableErrorMsg() {
        return this.unavailableErrorMsg;
    }

    public int hashCode() {
        int iHashCode = this.bill.hashCode() * 31;
        List<ShipmentDetail> list = this.shipmentDetails;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ShipmentDetail> list2 = this.shipmentDetailsV2;
        int iHashCode3 = (this.location.hashCode() + l.d((iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31, 31, this.items)) * 31;
        InstamartCoupon instamartCoupon = this.coupon;
        int iHashCode4 = (iHashCode3 + (instamartCoupon == null ? 0 : instamartCoupon.hashCode())) * 31;
        List<InstamartStoresInfo> list3 = this.storesInfo;
        int iB = w.b(w.b((iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31, 31, this.cartId), 31, this.type);
        InstamartSuperData instamartSuperData = this.superData;
        int iHashCode5 = (iB + (instamartSuperData == null ? 0 : instamartSuperData.hashCode())) * 31;
        InstamartMetaData instamartMetaData = this.metaData;
        int iHashCode6 = (iHashCode5 + (instamartMetaData == null ? 0 : instamartMetaData.hashCode())) * 31;
        String str = this.addressId;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deliveryType;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.slotId;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Comms comms = this.comms;
        int iHashCode10 = (iHashCode9 + (comms == null ? 0 : comms.hashCode())) * 31;
        PackagingInfo packagingInfo = this.packagingInfo;
        int iHashCode11 = (iHashCode10 + (packagingInfo == null ? 0 : packagingInfo.hashCode())) * 31;
        List<Consent> list4 = this.consents;
        int iHashCode12 = (iHashCode11 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Boolean bool = this.maxSaverUnlocked;
        int iHashCode13 = (iHashCode12 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.maxItemsReached;
        int iHashCode14 = (iHashCode13 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.sampleItemsMaxAdded;
        int iHashCode15 = (iHashCode14 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str4 = this.unavailableErrorMsg;
        int iHashCode16 = (iHashCode15 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list5 = this.preSelectedSpins;
        int iHashCode17 = (iHashCode16 + (list5 == null ? 0 : list5.hashCode())) * 31;
        Integer num = this.totalItemCount;
        return iHashCode17 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        InstamartBill instamartBill = this.bill;
        List<ShipmentDetail> list = this.shipmentDetails;
        List<ShipmentDetail> list2 = this.shipmentDetailsV2;
        List<InstamartItem> list3 = this.items;
        InstamartLocation instamartLocation = this.location;
        InstamartCoupon instamartCoupon = this.coupon;
        List<InstamartStoresInfo> list4 = this.storesInfo;
        String str = this.cartId;
        String str2 = this.type;
        InstamartSuperData instamartSuperData = this.superData;
        InstamartMetaData instamartMetaData = this.metaData;
        String str3 = this.addressId;
        String str4 = this.deliveryType;
        String str5 = this.slotId;
        Comms comms = this.comms;
        PackagingInfo packagingInfo = this.packagingInfo;
        List<Consent> list5 = this.consents;
        Boolean bool = this.maxSaverUnlocked;
        Boolean bool2 = this.maxItemsReached;
        Boolean bool3 = this.sampleItemsMaxAdded;
        String str6 = this.unavailableErrorMsg;
        List<String> list6 = this.preSelectedSpins;
        Integer num = this.totalItemCount;
        StringBuilder sb = new StringBuilder("GetIMCartData(bill=");
        sb.append(instamartBill);
        sb.append(", shipmentDetails=");
        sb.append(list);
        sb.append(", shipmentDetailsV2=");
        com.google.android.gms.internal.ads.a.y(sb, list2, ", items=", list3, ", location=");
        sb.append(instamartLocation);
        sb.append(", coupon=");
        sb.append(instamartCoupon);
        sb.append(", storesInfo=");
        androidx.activity.a.B(sb, list4, ", cartId=", str, ", type=");
        sb.append(str2);
        sb.append(", superData=");
        sb.append(instamartSuperData);
        sb.append(", metaData=");
        sb.append(instamartMetaData);
        sb.append(", addressId=");
        sb.append(str3);
        sb.append(", deliveryType=");
        androidx.compose.ui.unit.a.z(sb, str4, ", slotId=", str5, ", comms=");
        sb.append(comms);
        sb.append(", packagingInfo=");
        sb.append(packagingInfo);
        sb.append(", consents=");
        sb.append(list5);
        sb.append(", maxSaverUnlocked=");
        sb.append(bool);
        sb.append(", maxItemsReached=");
        a1.z(sb, bool2, ", sampleItemsMaxAdded=", bool3, ", unavailableErrorMsg=");
        androidx.activity.a.A(sb, str6, ", preSelectedSpins=", list6, ", totalItemCount=");
        return a1.l(sb, num, ")");
    }

    public GetIMCartData(@NotNull InstamartBill instamartBill, List<ShipmentDetail> list, List<ShipmentDetail> list2, @NotNull List<InstamartItem> list3, @NotNull InstamartLocation instamartLocation, InstamartCoupon instamartCoupon, List<InstamartStoresInfo> list4, @NotNull String str, @NotNull String str2, InstamartSuperData instamartSuperData, InstamartMetaData instamartMetaData, String str3, String str4, String str5, Comms comms, PackagingInfo packagingInfo, List<Consent> list5, Boolean bool, Boolean bool2, Boolean bool3, String str6, List<String> list6, Integer num) {
        instamartBill.getClass();
        list3.getClass();
        instamartLocation.getClass();
        str.getClass();
        str2.getClass();
        this.bill = instamartBill;
        this.shipmentDetails = list;
        this.shipmentDetailsV2 = list2;
        this.items = list3;
        this.location = instamartLocation;
        this.coupon = instamartCoupon;
        this.storesInfo = list4;
        this.cartId = str;
        this.type = str2;
        this.superData = instamartSuperData;
        this.metaData = instamartMetaData;
        this.addressId = str3;
        this.deliveryType = str4;
        this.slotId = str5;
        this.comms = comms;
        this.packagingInfo = packagingInfo;
        this.consents = list5;
        this.maxSaverUnlocked = bool;
        this.maxItemsReached = bool2;
        this.sampleItemsMaxAdded = bool3;
        this.unavailableErrorMsg = str6;
        this.preSelectedSpins = list6;
        this.totalItemCount = num;
    }

    public /* synthetic */ GetIMCartData(InstamartBill instamartBill, List list, List list2, List list3, InstamartLocation instamartLocation, InstamartCoupon instamartCoupon, List list4, String str, String str2, InstamartSuperData instamartSuperData, InstamartMetaData instamartMetaData, String str3, String str4, String str5, Comms comms, PackagingInfo packagingInfo, List list5, Boolean bool, Boolean bool2, Boolean bool3, String str6, List list6, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(instamartBill, (i2 & 2) != 0 ? null : list, (i2 & 4) != 0 ? null : list2, list3, instamartLocation, (i2 & 32) != 0 ? null : instamartCoupon, (i2 & 64) != 0 ? null : list4, str, str2, (i2 & 512) != 0 ? null : instamartSuperData, (i2 & 1024) != 0 ? null : instamartMetaData, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str3, (i2 & 4096) != 0 ? null : str4, (i2 & 8192) != 0 ? null : str5, (i2 & 16384) != 0 ? null : comms, (32768 & i2) != 0 ? null : packagingInfo, (65536 & i2) != 0 ? null : list5, (131072 & i2) != 0 ? null : bool, (262144 & i2) != 0 ? null : bool2, (524288 & i2) != 0 ? null : bool3, (1048576 & i2) != 0 ? null : str6, (2097152 & i2) != 0 ? null : list6, (i2 & 4194304) != 0 ? null : num);
    }
}
