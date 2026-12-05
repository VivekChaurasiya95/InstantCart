package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.facebook.appevents.j;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.instamart_base.utils.VegClassifier;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\bK\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bD\b\u0087\b\u0018\u0000 î\u00012\u00020\u00012\u00020\u0002:\u0004ï\u0001î\u0001B\u009d\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001e\u001a\u00020\u0010\u0012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\u0006\u0010 \u001a\u00020\u0010\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010$\u001a\u00020\u0010\u0012\u0006\u0010%\u001a\u00020\u0010\u0012\b\b\u0002\u0010&\u001a\u00020\u0010\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\u0012\b\u0002\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010\f\u0012\b\b\u0002\u0010.\u001a\u00020-\u0012\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\b\b\u0002\u00100\u001a\u00020\u0010\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000103\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\b\b\u0002\u00107\u001a\u00020\u0010\u0012\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000109\u0012\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\f\u0012\u0010\b\u0002\u0010>\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010\f\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010B\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D\u0012\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010G\u001a\u00020\u0010\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J¢\u0006\u0004\bL\u0010MB«\u0004\b\u0010\u0012\u0006\u0010O\u001a\u00020N\u0012\u0006\u0010P\u001a\u00020N\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u0010\u001e\u001a\u00020\u0010\u0012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\u0006\u0010 \u001a\u00020\u0010\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010$\u001a\u00020\u0010\u0012\u0006\u0010%\u001a\u00020\u0010\u0012\u0006\u0010&\u001a\u00020\u0010\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u0012\u0010\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010\f\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u0012\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\u0006\u00100\u001a\u00020\u0010\u0012\b\u00102\u001a\u0004\u0018\u000101\u0012\b\u00104\u001a\u0004\u0018\u000103\u0012\b\u00106\u001a\u0004\u0018\u000105\u0012\u0006\u00107\u001a\u00020\u0010\u0012\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\b\u0010:\u001a\u0004\u0018\u000109\u0012\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010\f\u0012\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010\f\u0012\b\u0010@\u001a\u0004\u0018\u00010?\u0012\b\u0010A\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010C\u001a\u0004\u0018\u00010B\u0012\b\u0010E\u001a\u0004\u0018\u00010D\u0012\b\u0010F\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010G\u001a\u00020\u0010\u0012\b\u0010I\u001a\u0004\u0018\u00010H\u0012\b\u0010K\u001a\u0004\u0018\u00010J\u0012\b\u0010R\u001a\u0004\u0018\u00010Q¢\u0006\u0004\bL\u0010SJ\r\u0010T\u001a\u00020N¢\u0006\u0004\bT\u0010UJ\u001d\u0010Z\u001a\u00020Y2\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020N¢\u0006\u0004\bZ\u0010[J\u0010\u0010\\\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\\\u0010]J\u0010\u0010^\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b^\u0010]J\u0010\u0010_\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b_\u0010]J\u0010\u0010`\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b`\u0010]J\u0010\u0010a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\ba\u0010]J\u0010\u0010b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bb\u0010]J\u0010\u0010c\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bc\u0010]J\u0010\u0010d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bd\u0010]J\u0016\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003¢\u0006\u0004\be\u0010fJ\u0016\u0010g\u001a\b\u0012\u0004\u0012\u00020\u000e0\fHÆ\u0003¢\u0006\u0004\bg\u0010fJ\u0010\u0010h\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\bh\u0010iJ\u0010\u0010j\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\bj\u0010iJ\u0010\u0010k\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\bk\u0010lJ\u0010\u0010m\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bm\u0010]J\u0010\u0010n\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\bn\u0010oJ\u0010\u0010p\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\bp\u0010qJ\u0010\u0010r\u001a\u00020\u001aHÆ\u0003¢\u0006\u0004\br\u0010sJ\u0010\u0010t\u001a\u00020\u001cHÆ\u0003¢\u0006\u0004\bt\u0010uJ\u0010\u0010v\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\bv\u0010iJ\u0018\u0010w\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bw\u0010fJ\u0010\u0010x\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\bx\u0010iJ\u0012\u0010y\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\by\u0010]J\u0012\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bz\u0010]J\u0012\u0010{\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b{\u0010]J\u0010\u0010|\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b|\u0010iJ\u0010\u0010}\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b}\u0010iJ\u0010\u0010~\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b~\u0010iJ\u0013\u0010\u007f\u001a\u0004\u0018\u00010'HÆ\u0003¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0015\u0010\u0081\u0001\u001a\u0004\u0018\u00010)HÆ\u0003¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001c\u0010\u0083\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010\fHÆ\u0003¢\u0006\u0005\b\u0083\u0001\u0010fJ\u0013\u0010\u0084\u0001\u001a\u00020-HÆ\u0003¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001a\u0010\u0086\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003¢\u0006\u0005\b\u0086\u0001\u0010fJ\u0012\u0010\u0087\u0001\u001a\u00020\u0010HÆ\u0003¢\u0006\u0005\b\u0087\u0001\u0010iJ\u0015\u0010\u0088\u0001\u001a\u0004\u0018\u000101HÆ\u0003¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0015\u0010\u008a\u0001\u001a\u0004\u0018\u000103HÆ\u0003¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0015\u0010\u008c\u0001\u001a\u0004\u0018\u000105HÆ\u0003¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0012\u0010\u008e\u0001\u001a\u00020\u0010HÆ\u0003¢\u0006\u0005\b\u008e\u0001\u0010iJ\u001a\u0010\u008f\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003¢\u0006\u0005\b\u008f\u0001\u0010fJ\u0015\u0010\u0090\u0001\u001a\u0004\u0018\u000109HÆ\u0003¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0018\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020;0\fHÆ\u0003¢\u0006\u0005\b\u0092\u0001\u0010fJ\u001a\u0010\u0093\u0001\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010\fHÆ\u0003¢\u0006\u0005\b\u0093\u0001\u0010fJ\u0015\u0010\u0094\u0001\u001a\u0004\u0018\u00010?HÆ\u0003¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0014\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u0096\u0001\u0010]J\u0015\u0010\u0097\u0001\u001a\u0004\u0018\u00010BHÆ\u0003¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0015\u0010\u0099\u0001\u001a\u0004\u0018\u00010DHÆ\u0003¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0014\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0005\b\u009b\u0001\u0010]J\u0012\u0010\u009c\u0001\u001a\u00020\u0010HÆ\u0003¢\u0006\u0005\b\u009c\u0001\u0010iJ\u0015\u0010\u009d\u0001\u001a\u0004\u0018\u00010HHÆ\u0003¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0015\u0010\u009f\u0001\u001a\u0004\u0018\u00010JHÆ\u0003¢\u0006\u0006\b\u009f\u0001\u0010 \u0001JÙ\u0004\u0010¡\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00102\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\b\b\u0002\u0010 \u001a\u00020\u00102\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010$\u001a\u00020\u00102\b\b\u0002\u0010%\u001a\u00020\u00102\b\b\u0002\u0010&\u001a\u00020\u00102\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\u0012\b\u0002\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010\f2\b\b\u0002\u0010.\u001a\u00020-2\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\b\b\u0002\u00100\u001a\u00020\u00102\n\b\u0002\u00102\u001a\u0004\u0018\u0001012\n\b\u0002\u00104\u001a\u0004\u0018\u0001032\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\b\b\u0002\u00107\u001a\u00020\u00102\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\n\b\u0002\u0010:\u001a\u0004\u0018\u0001092\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\f2\u0010\b\u0002\u0010>\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010\f2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010C\u001a\u0004\u0018\u00010B2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010G\u001a\u00020\u00102\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010JHÆ\u0001¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0012\u0010£\u0001\u001a\u00020\u0003HÖ\u0001¢\u0006\u0005\b£\u0001\u0010]J\u0012\u0010¤\u0001\u001a\u00020NHÖ\u0001¢\u0006\u0005\b¤\u0001\u0010UJ\u001f\u0010§\u0001\u001a\u00020\u00102\n\u0010¦\u0001\u001a\u0005\u0018\u00010¥\u0001HÖ\u0003¢\u0006\u0006\b§\u0001\u0010¨\u0001J/\u0010°\u0001\u001a\u00020Y2\u0007\u0010©\u0001\u001a\u00020\u00002\b\u0010«\u0001\u001a\u00030ª\u00012\b\u0010\u00ad\u0001\u001a\u00030¬\u0001H\u0001¢\u0006\u0006\b®\u0001\u0010¯\u0001R\u0019\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\u000e\n\u0005\b\u0004\u0010±\u0001\u001a\u0005\b²\u0001\u0010]R\u0019\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\u000e\n\u0005\b\u0005\u0010±\u0001\u001a\u0005\b³\u0001\u0010]R\u0019\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\u000e\n\u0005\b\u0006\u0010±\u0001\u001a\u0005\b´\u0001\u0010]R\u0019\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\u000e\n\u0005\b\u0007\u0010±\u0001\u001a\u0005\bµ\u0001\u0010]R\u0019\u0010\b\u001a\u00020\u00038\u0006¢\u0006\u000e\n\u0005\b\b\u0010±\u0001\u001a\u0005\b¶\u0001\u0010]R\u0019\u0010\t\u001a\u00020\u00038\u0006¢\u0006\u000e\n\u0005\b\t\u0010±\u0001\u001a\u0005\b·\u0001\u0010]R\u0019\u0010\n\u001a\u00020\u00038\u0006¢\u0006\u000e\n\u0005\b\n\u0010±\u0001\u001a\u0005\b¸\u0001\u0010]R\u0019\u0010\u000b\u001a\u00020\u00038\u0006¢\u0006\u000e\n\u0005\b\u000b\u0010±\u0001\u001a\u0005\b¹\u0001\u0010]R\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f8\u0006¢\u0006\u000e\n\u0005\b\r\u0010º\u0001\u001a\u0005\b»\u0001\u0010fR\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\f8\u0006¢\u0006\u000e\n\u0005\b\u000f\u0010º\u0001\u001a\u0005\b¼\u0001\u0010fR\u0018\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\r\n\u0005\b\u0011\u0010½\u0001\u001a\u0004\b\u0011\u0010iR\u0018\u0010\u0012\u001a\u00020\u00108\u0006¢\u0006\r\n\u0005\b\u0012\u0010½\u0001\u001a\u0004\b\u0012\u0010iR\u0019\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\u000e\n\u0005\b\u0014\u0010¾\u0001\u001a\u0005\b¿\u0001\u0010lR\u0019\u0010\u0015\u001a\u00020\u00038\u0006¢\u0006\u000e\n\u0005\b\u0015\u0010±\u0001\u001a\u0005\bÀ\u0001\u0010]R\u0019\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\u000e\n\u0005\b\u0017\u0010Á\u0001\u001a\u0005\bÂ\u0001\u0010oR\u0019\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\u000e\n\u0005\b\u0019\u0010Ã\u0001\u001a\u0005\bÄ\u0001\u0010qR\u0019\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\u000e\n\u0005\b\u001b\u0010Å\u0001\u001a\u0005\bÆ\u0001\u0010sR\u0019\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\u000e\n\u0005\b\u001d\u0010Ç\u0001\u001a\u0005\bÈ\u0001\u0010uR\u0019\u0010\u001e\u001a\u00020\u00108\u0006¢\u0006\u000e\n\u0005\b\u001e\u0010½\u0001\u001a\u0005\bÉ\u0001\u0010iR!\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f8\u0006¢\u0006\u000e\n\u0005\b\u001f\u0010º\u0001\u001a\u0005\bÊ\u0001\u0010fR\u0018\u0010 \u001a\u00020\u00108\u0006¢\u0006\r\n\u0005\b \u0010½\u0001\u001a\u0004\b \u0010iR\u001b\u0010!\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b!\u0010±\u0001\u001a\u0005\bË\u0001\u0010]R\u001b\u0010\"\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b\"\u0010±\u0001\u001a\u0005\bÌ\u0001\u0010]R\u001b\u0010#\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\b#\u0010±\u0001\u001a\u0005\bÍ\u0001\u0010]R\u0019\u0010$\u001a\u00020\u00108\u0006¢\u0006\u000e\n\u0005\b$\u0010½\u0001\u001a\u0005\bÎ\u0001\u0010iR\u0018\u0010%\u001a\u00020\u00108\u0006¢\u0006\r\n\u0005\b%\u0010½\u0001\u001a\u0004\b%\u0010iR\u0018\u0010&\u001a\u00020\u00108\u0006¢\u0006\r\n\u0005\b&\u0010½\u0001\u001a\u0004\b&\u0010iR\u001c\u0010(\u001a\u0004\u0018\u00010'8\u0006¢\u0006\u000f\n\u0005\b(\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010\u0080\u0001R\u001c\u0010*\u001a\u0004\u0018\u00010)8\u0006¢\u0006\u000f\n\u0005\b*\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010\u0082\u0001R#\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010\f8\u0006¢\u0006\u000e\n\u0005\b,\u0010º\u0001\u001a\u0005\bÓ\u0001\u0010fR\u001a\u0010.\u001a\u00020-8\u0006¢\u0006\u000f\n\u0005\b.\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010\u0085\u0001R!\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f8\u0006¢\u0006\u000e\n\u0005\b/\u0010º\u0001\u001a\u0005\bÖ\u0001\u0010fR\u0018\u00100\u001a\u00020\u00108\u0006¢\u0006\r\n\u0005\b0\u0010½\u0001\u001a\u0004\b0\u0010iR\u001c\u00102\u001a\u0004\u0018\u0001018\u0006¢\u0006\u000f\n\u0005\b2\u0010×\u0001\u001a\u0006\bØ\u0001\u0010\u0089\u0001R\u001c\u00104\u001a\u0004\u0018\u0001038\u0006¢\u0006\u000f\n\u0005\b4\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010\u008b\u0001R\u001c\u00106\u001a\u0004\u0018\u0001058\u0006¢\u0006\u000f\n\u0005\b6\u0010Û\u0001\u001a\u0006\bÜ\u0001\u0010\u008d\u0001R\u0018\u00107\u001a\u00020\u00108\u0006¢\u0006\r\n\u0005\b7\u0010½\u0001\u001a\u0004\b7\u0010iR!\u00108\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f8\u0006¢\u0006\u000e\n\u0005\b8\u0010º\u0001\u001a\u0005\bÝ\u0001\u0010fR\u001c\u0010:\u001a\u0004\u0018\u0001098\u0006¢\u0006\u000f\n\u0005\b:\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010\u0091\u0001R\u001f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\f8\u0006¢\u0006\u000e\n\u0005\b<\u0010º\u0001\u001a\u0005\bà\u0001\u0010fR!\u0010>\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010\f8\u0006¢\u0006\u000e\n\u0005\b>\u0010º\u0001\u001a\u0005\bá\u0001\u0010fR\u001c\u0010@\u001a\u0004\u0018\u00010?8\u0006¢\u0006\u000f\n\u0005\b@\u0010â\u0001\u001a\u0006\bã\u0001\u0010\u0095\u0001R\u001b\u0010A\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\bA\u0010±\u0001\u001a\u0005\bä\u0001\u0010]R\u001c\u0010C\u001a\u0004\u0018\u00010B8\u0006¢\u0006\u000f\n\u0005\bC\u0010å\u0001\u001a\u0006\bæ\u0001\u0010\u0098\u0001R\u001c\u0010E\u001a\u0004\u0018\u00010D8\u0006¢\u0006\u000f\n\u0005\bE\u0010ç\u0001\u001a\u0006\bè\u0001\u0010\u009a\u0001R\u001b\u0010F\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u000e\n\u0005\bF\u0010±\u0001\u001a\u0005\bé\u0001\u0010]R\u0018\u0010G\u001a\u00020\u00108\u0006¢\u0006\r\n\u0005\bG\u0010½\u0001\u001a\u0004\bG\u0010iR\u001c\u0010I\u001a\u0004\u0018\u00010H8\u0006¢\u0006\u000f\n\u0005\bI\u0010ê\u0001\u001a\u0006\bë\u0001\u0010\u009e\u0001R\u001c\u0010K\u001a\u0004\u0018\u00010J8\u0006¢\u0006\u000f\n\u0005\bK\u0010ì\u0001\u001a\u0006\bí\u0001\u0010 \u0001¨\u0006ð\u0001"}, d2 = {"Lin/swiggy/android/instamart_base/product/Variation;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "itemId", "spinId", "storeId", "name", "quantityPrimaryDescription", "quantitySecondaryDescription", "subCategoryType", "brandName", "", "images", "Lin/swiggy/android/instamart_base/product/MediaItem;", "mediaItems", "", "isListingVariant", "isSuperSaver", "Lin/swiggy/android/instamart_base/product/Price;", "price", "category", "Lin/swiggy/android/instamart_base/product/Dimension;", "dimension", "Lin/swiggy/android/instamart_base/product/SlotInfo;", "slotInfo", "Lin/swiggy/android/instamart_base/product/CartConstraintsInfo;", "cartConstraintsInfo", "Lin/swiggy/android/instamart_base/product/Weight;", "weightInfo", "inStock", "couponLessOffers", "isStockLimited", "shipmentId", "shortDescription", "shipmentIdV2", "externalPharmacyItem", "isRxRequired", "isKycRequired", "Lin/swiggy/android/instamart_base/product/RxTag;", "rxTag", "Lin/swiggy/android/instamart_base/product/HealthTag;", "healthTag", "Lin/swiggy/android/instamart_base/product/DefaultTag;", "defaultTag", "Lin/swiggy/android/instamart_base/utils/VegClassifier;", "vegClassifier", "attributeTags", "isPrintItem", "Lin/swiggy/android/instamart_base/product/PrintAttributes;", "printAttributes", "Lin/swiggy/android/instamart_base/product/VariantSla;", "sla", "Lin/swiggy/android/instamart_base/product/InstamartProductRating;", "instamartProductRating", "isWishListed", "aiAttributeTags", "Lin/swiggy/android/instamart_base/product/EmiInfo;", "emiInfo", "Lin/swiggy/android/instamart_base/product/OfferPanel;", "offerPanels", "Lin/swiggy/android/instamart_base/product/OfferCallout;", "offerCallout", "Lin/swiggy/android/instamart_base/product/StealDealInfo;", "stealDealInfo", "superCategory", "Lin/swiggy/android/instamart_base/product/OBDCalloutInfo;", "obdCallOut", "Lin/swiggy/android/instamart_base/product/PrebookInfo;", "prebookInfo", "quantityLeftText", "isSwitchItem", "Lin/swiggy/android/instamart_base/product/SwitchStyleAttributes;", "switchStyleAttributes", "Lin/swiggy/android/instamart_base/product/VariationStyleAttributes;", "styleAttributes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLin/swiggy/android/instamart_base/product/Price;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/Dimension;Lin/swiggy/android/instamart_base/product/SlotInfo;Lin/swiggy/android/instamart_base/product/CartConstraintsInfo;Lin/swiggy/android/instamart_base/product/Weight;ZLjava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLin/swiggy/android/instamart_base/product/RxTag;Lin/swiggy/android/instamart_base/product/HealthTag;Ljava/util/List;Lin/swiggy/android/instamart_base/utils/VegClassifier;Ljava/util/List;ZLin/swiggy/android/instamart_base/product/PrintAttributes;Lin/swiggy/android/instamart_base/product/VariantSla;Lin/swiggy/android/instamart_base/product/InstamartProductRating;ZLjava/util/List;Lin/swiggy/android/instamart_base/product/EmiInfo;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/instamart_base/product/StealDealInfo;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/OBDCalloutInfo;Lin/swiggy/android/instamart_base/product/PrebookInfo;Ljava/lang/String;ZLin/swiggy/android/instamart_base/product/SwitchStyleAttributes;Lin/swiggy/android/instamart_base/product/VariationStyleAttributes;)V", "", "seen0", "seen1", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLin/swiggy/android/instamart_base/product/Price;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/Dimension;Lin/swiggy/android/instamart_base/product/SlotInfo;Lin/swiggy/android/instamart_base/product/CartConstraintsInfo;Lin/swiggy/android/instamart_base/product/Weight;ZLjava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLin/swiggy/android/instamart_base/product/RxTag;Lin/swiggy/android/instamart_base/product/HealthTag;Ljava/util/List;Lin/swiggy/android/instamart_base/utils/VegClassifier;Ljava/util/List;ZLin/swiggy/android/instamart_base/product/PrintAttributes;Lin/swiggy/android/instamart_base/product/VariantSla;Lin/swiggy/android/instamart_base/product/InstamartProductRating;ZLjava/util/List;Lin/swiggy/android/instamart_base/product/EmiInfo;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/instamart_base/product/StealDealInfo;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/OBDCalloutInfo;Lin/swiggy/android/instamart_base/product/PrebookInfo;Ljava/lang/String;ZLin/swiggy/android/instamart_base/product/SwitchStyleAttributes;Lin/swiggy/android/instamart_base/product/VariationStyleAttributes;Lkotlinx/serialization/internal/u1;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "()Ljava/util/List;", "component10", "component11", "()Z", "component12", "component13", "()Lin/swiggy/android/instamart_base/product/Price;", "component14", "component15", "()Lin/swiggy/android/instamart_base/product/Dimension;", "component16", "()Lin/swiggy/android/instamart_base/product/SlotInfo;", "component17", "()Lin/swiggy/android/instamart_base/product/CartConstraintsInfo;", "component18", "()Lin/swiggy/android/instamart_base/product/Weight;", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "()Lin/swiggy/android/instamart_base/product/RxTag;", "component29", "()Lin/swiggy/android/instamart_base/product/HealthTag;", "component30", "component31", "()Lin/swiggy/android/instamart_base/utils/VegClassifier;", "component32", "component33", "component34", "()Lin/swiggy/android/instamart_base/product/PrintAttributes;", "component35", "()Lin/swiggy/android/instamart_base/product/VariantSla;", "component36", "()Lin/swiggy/android/instamart_base/product/InstamartProductRating;", "component37", "component38", "component39", "()Lin/swiggy/android/instamart_base/product/EmiInfo;", "component40", "component41", "component42", "()Lin/swiggy/android/instamart_base/product/StealDealInfo;", "component43", "component44", "()Lin/swiggy/android/instamart_base/product/OBDCalloutInfo;", "component45", "()Lin/swiggy/android/instamart_base/product/PrebookInfo;", "component46", "component47", "component48", "()Lin/swiggy/android/instamart_base/product/SwitchStyleAttributes;", "component49", "()Lin/swiggy/android/instamart_base/product/VariationStyleAttributes;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLin/swiggy/android/instamart_base/product/Price;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/Dimension;Lin/swiggy/android/instamart_base/product/SlotInfo;Lin/swiggy/android/instamart_base/product/CartConstraintsInfo;Lin/swiggy/android/instamart_base/product/Weight;ZLjava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLin/swiggy/android/instamart_base/product/RxTag;Lin/swiggy/android/instamart_base/product/HealthTag;Ljava/util/List;Lin/swiggy/android/instamart_base/utils/VegClassifier;Ljava/util/List;ZLin/swiggy/android/instamart_base/product/PrintAttributes;Lin/swiggy/android/instamart_base/product/VariantSla;Lin/swiggy/android/instamart_base/product/InstamartProductRating;ZLjava/util/List;Lin/swiggy/android/instamart_base/product/EmiInfo;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/instamart_base/product/StealDealInfo;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/OBDCalloutInfo;Lin/swiggy/android/instamart_base/product/PrebookInfo;Ljava/lang/String;ZLin/swiggy/android/instamart_base/product/SwitchStyleAttributes;Lin/swiggy/android/instamart_base/product/VariationStyleAttributes;)Lin/swiggy/android/instamart_base/product/Variation;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/Variation;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getItemId", "getSpinId", "getStoreId", "getName", "getQuantityPrimaryDescription", "getQuantitySecondaryDescription", "getSubCategoryType", "getBrandName", "Ljava/util/List;", "getImages", "getMediaItems", "Z", "Lin/swiggy/android/instamart_base/product/Price;", "getPrice", "getCategory", "Lin/swiggy/android/instamart_base/product/Dimension;", "getDimension", "Lin/swiggy/android/instamart_base/product/SlotInfo;", "getSlotInfo", "Lin/swiggy/android/instamart_base/product/CartConstraintsInfo;", "getCartConstraintsInfo", "Lin/swiggy/android/instamart_base/product/Weight;", "getWeightInfo", "getInStock", "getCouponLessOffers", "getShipmentId", "getShortDescription", "getShipmentIdV2", "getExternalPharmacyItem", "Lin/swiggy/android/instamart_base/product/RxTag;", "getRxTag", "Lin/swiggy/android/instamart_base/product/HealthTag;", "getHealthTag", "getDefaultTag", "Lin/swiggy/android/instamart_base/utils/VegClassifier;", "getVegClassifier", "getAttributeTags", "Lin/swiggy/android/instamart_base/product/PrintAttributes;", "getPrintAttributes", "Lin/swiggy/android/instamart_base/product/VariantSla;", "getSla", "Lin/swiggy/android/instamart_base/product/InstamartProductRating;", "getInstamartProductRating", "getAiAttributeTags", "Lin/swiggy/android/instamart_base/product/EmiInfo;", "getEmiInfo", "getOfferPanels", "getOfferCallout", "Lin/swiggy/android/instamart_base/product/StealDealInfo;", "getStealDealInfo", "getSuperCategory", "Lin/swiggy/android/instamart_base/product/OBDCalloutInfo;", "getObdCallOut", "Lin/swiggy/android/instamart_base/product/PrebookInfo;", "getPrebookInfo", "getQuantityLeftText", "Lin/swiggy/android/instamart_base/product/SwitchStyleAttributes;", "getSwitchStyleAttributes", "Lin/swiggy/android/instamart_base/product/VariationStyleAttributes;", "getStyleAttributes", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class Variation implements Serializable, Parcelable {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;
    private final List<String> aiAttributeTags;
    private final List<String> attributeTags;

    @NotNull
    private final String brandName;

    @NotNull
    private final CartConstraintsInfo cartConstraintsInfo;

    @NotNull
    private final String category;
    private final List<String> couponLessOffers;
    private final List<DefaultTag> defaultTag;

    @NotNull
    private final Dimension dimension;
    private final EmiInfo emiInfo;
    private final boolean externalPharmacyItem;
    private final HealthTag healthTag;

    @NotNull
    private final List<String> images;
    private final boolean inStock;
    private final InstamartProductRating instamartProductRating;
    private final boolean isKycRequired;
    private final boolean isListingVariant;
    private final boolean isPrintItem;
    private final boolean isRxRequired;
    private final boolean isStockLimited;
    private final boolean isSuperSaver;
    private final boolean isSwitchItem;
    private final boolean isWishListed;

    @NotNull
    private final String itemId;

    @NotNull
    private final List<MediaItem> mediaItems;

    @NotNull
    private final String name;
    private final OBDCalloutInfo obdCallOut;
    private final List<OfferCallout> offerCallout;

    @NotNull
    private final List<OfferPanel> offerPanels;
    private final PrebookInfo prebookInfo;

    @NotNull
    private final Price price;
    private final PrintAttributes printAttributes;
    private final String quantityLeftText;

    @NotNull
    private final String quantityPrimaryDescription;

    @NotNull
    private final String quantitySecondaryDescription;
    private final RxTag rxTag;
    private final String shipmentId;
    private final String shipmentIdV2;
    private final String shortDescription;
    private final VariantSla sla;

    @NotNull
    private final SlotInfo slotInfo;

    @NotNull
    private final String spinId;
    private final StealDealInfo stealDealInfo;

    @NotNull
    private final String storeId;
    private final VariationStyleAttributes styleAttributes;

    @NotNull
    private final String subCategoryType;
    private final String superCategory;
    private final SwitchStyleAttributes switchStyleAttributes;

    @NotNull
    private final VegClassifier vegClassifier;

    @NotNull
    private final Weight weightInfo;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<Variation> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/Variation$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/Variation;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return Variation$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<Variation> {
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Failed to calculate best type for var: r1v25 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v25 ??, new type: android.os.Parcelable$Creator<in.swiggy.android.instamart_base.product.VariantSla>
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v26 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v26 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v29 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v29 ??, new type: android.os.Parcelable$Creator<in.swiggy.android.instamart_base.product.InstamartProductRating>
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v30 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v30 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v70 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v70 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r1v71 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v71 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r3v16 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v16 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r3v5 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v5 ??, new type: android.os.Parcelable$Creator<in.swiggy.android.instamart_base.product.PrintAttributes>
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r3v5 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v5 ??, new type: android.os.Parcelable$Creator<in.swiggy.android.instamart_base.product.PrintAttributes>
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r3v6 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v6 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
         */
        /* JADX WARN: Failed to calculate best type for var: r3v6 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v6 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException
         */
        /*  JADX ERROR: Types fix failed
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v7 ??, new type: java.lang.Object
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
            */
        @Override // android.os.Parcelable.Creator
        public final in.swiggy.android.instamart_base.product.Variation createFromParcel(android.os.Parcel r51) {
            /*
                Method dump skipped, instruction units count: 728
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.instamart_base.product.Variation.Creator.createFromParcel(android.os.Parcel):in.swiggy.android.instamart_base.product.Variation");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Variation[] newArray(int i2) {
            return new Variation[i2];
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(7)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(8)), null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(9)), null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(10)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(11)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(12)), null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(13)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(14)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(15)), null, null, null, null, null, null, null, null};
    }

    public Variation(int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, List list2, boolean z, boolean z2, Price price, String str9, Dimension dimension, SlotInfo slotInfo, CartConstraintsInfo cartConstraintsInfo, Weight weight, boolean z3, List list3, boolean z4, String str10, String str11, String str12, boolean z5, boolean z6, boolean z7, RxTag rxTag, HealthTag healthTag, List list4, VegClassifier vegClassifier, List list5, boolean z8, PrintAttributes printAttributes, VariantSla variantSla, InstamartProductRating instamartProductRating, boolean z9, List list6, EmiInfo emiInfo, List list7, List list8, StealDealInfo stealDealInfo, String str13, OBDCalloutInfo oBDCalloutInfo, PrebookInfo prebookInfo, String str14, boolean z10, SwitchStyleAttributes switchStyleAttributes, VariationStyleAttributes variationStyleAttributes, u1 u1Var) {
        if (-2095054849 != (i2 & (-2095054849))) {
            a2.a(new int[]{i2, i3}, new int[]{-2095054849, 0}, Variation$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.itemId = str;
        this.spinId = str2;
        this.storeId = str3;
        this.name = str4;
        this.quantityPrimaryDescription = str5;
        this.quantitySecondaryDescription = str6;
        this.subCategoryType = str7;
        this.brandName = str8;
        this.images = list;
        this.mediaItems = list2;
        this.isListingVariant = z;
        this.isSuperSaver = z2;
        this.price = price;
        this.category = str9;
        this.dimension = dimension;
        this.slotInfo = slotInfo;
        this.cartConstraintsInfo = cartConstraintsInfo;
        this.weightInfo = weight;
        this.inStock = z3;
        this.couponLessOffers = list3;
        this.isStockLimited = z4;
        if ((2097152 & i2) == 0) {
            this.shipmentId = null;
        } else {
            this.shipmentId = str10;
        }
        if ((4194304 & i2) == 0) {
            this.shortDescription = null;
        } else {
            this.shortDescription = str11;
        }
        if ((8388608 & i2) == 0) {
            this.shipmentIdV2 = null;
        } else {
            this.shipmentIdV2 = str12;
        }
        this.externalPharmacyItem = z5;
        this.isRxRequired = z6;
        if ((67108864 & i2) == 0) {
            this.isKycRequired = false;
        } else {
            this.isKycRequired = z7;
        }
        if ((134217728 & i2) == 0) {
            this.rxTag = null;
        } else {
            this.rxTag = rxTag;
        }
        if ((268435456 & i2) == 0) {
            this.healthTag = null;
        } else {
            this.healthTag = healthTag;
        }
        if ((536870912 & i2) == 0) {
            this.defaultTag = null;
        } else {
            this.defaultTag = list4;
        }
        this.vegClassifier = (i2 & 1073741824) == 0 ? VegClassifier.INVALID : vegClassifier;
        this.attributeTags = list5;
        if ((i3 & 1) == 0) {
            this.isPrintItem = false;
        } else {
            this.isPrintItem = z8;
        }
        if ((i3 & 2) == 0) {
            this.printAttributes = null;
        } else {
            this.printAttributes = printAttributes;
        }
        if ((i3 & 4) == 0) {
            this.sla = null;
        } else {
            this.sla = variantSla;
        }
        if ((i3 & 8) == 0) {
            this.instamartProductRating = null;
        } else {
            this.instamartProductRating = instamartProductRating;
        }
        if ((i3 & 16) == 0) {
            this.isWishListed = false;
        } else {
            this.isWishListed = z9;
        }
        if ((i3 & 32) == 0) {
            this.aiAttributeTags = null;
        } else {
            this.aiAttributeTags = list6;
        }
        if ((i3 & 64) == 0) {
            this.emiInfo = null;
        } else {
            this.emiInfo = emiInfo;
        }
        this.offerPanels = (i3 & 128) == 0 ? EmptyList.f87280a : list7;
        if ((i3 & 256) == 0) {
            this.offerCallout = null;
        } else {
            this.offerCallout = list8;
        }
        if ((i3 & 512) == 0) {
            this.stealDealInfo = null;
        } else {
            this.stealDealInfo = stealDealInfo;
        }
        if ((i3 & 1024) == 0) {
            this.superCategory = null;
        } else {
            this.superCategory = str13;
        }
        if ((i3 & Barcode.FORMAT_PDF417) == 0) {
            this.obdCallOut = null;
        } else {
            this.obdCallOut = oBDCalloutInfo;
        }
        if ((i3 & 4096) == 0) {
            this.prebookInfo = null;
        } else {
            this.prebookInfo = prebookInfo;
        }
        if ((i3 & 8192) == 0) {
            this.quantityLeftText = null;
        } else {
            this.quantityLeftText = str14;
        }
        if ((i3 & 16384) == 0) {
            this.isSwitchItem = false;
        } else {
            this.isSwitchItem = z10;
        }
        if ((32768 & i3) == 0) {
            this.switchStyleAttributes = null;
        } else {
            this.switchStyleAttributes = switchStyleAttributes;
        }
        if ((65536 & i3) == 0) {
            this.styleAttributes = null;
        } else {
            this.styleAttributes = variationStyleAttributes;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(MediaItem$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new e(j.x(DefaultTag$$serializer.INSTANCE), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _childSerializers$_anonymous_$3() {
        VegClassifier[] vegClassifierArrValues = VegClassifier.values();
        vegClassifierArrValues.getClass();
        return new b0("in.swiggy.android.instamart_base.utils.VegClassifier", vegClassifierArrValues);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
        return new e(OfferPanel$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$7() {
        return new e(OfferCallout$$serializer.INSTANCE, 0);
    }

    public static final void write$Self$instamart_base(Variation self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.itemId);
        output.z(serialDesc, 1, self.spinId);
        output.z(serialDesc, 2, self.storeId);
        output.z(serialDesc, 3, self.name);
        output.z(serialDesc, 4, self.quantityPrimaryDescription);
        output.z(serialDesc, 5, self.quantitySecondaryDescription);
        output.z(serialDesc, 6, self.subCategoryType);
        output.z(serialDesc, 7, self.brandName);
        output.C(serialDesc, 8, lazyArr[8].getF87262a(), self.images);
        output.C(serialDesc, 9, lazyArr[9].getF87262a(), self.mediaItems);
        output.y(serialDesc, 10, self.isListingVariant);
        output.y(serialDesc, 11, self.isSuperSaver);
        output.C(serialDesc, 12, Price$$serializer.INSTANCE, self.price);
        output.z(serialDesc, 13, self.category);
        output.C(serialDesc, 14, Dimension$$serializer.INSTANCE, self.dimension);
        output.C(serialDesc, 15, SlotInfo$$serializer.INSTANCE, self.slotInfo);
        output.C(serialDesc, 16, CartConstraintsInfo$$serializer.INSTANCE, self.cartConstraintsInfo);
        output.C(serialDesc, 17, Weight$$serializer.INSTANCE, self.weightInfo);
        output.y(serialDesc, 18, self.inStock);
        output.i(serialDesc, 19, lazyArr[19].getF87262a(), self.couponLessOffers);
        output.y(serialDesc, 20, self.isStockLimited);
        if (output.o(serialDesc) || self.shipmentId != null) {
            output.i(serialDesc, 21, z1.f88597a, self.shipmentId);
        }
        if (output.o(serialDesc) || self.shortDescription != null) {
            output.i(serialDesc, 22, z1.f88597a, self.shortDescription);
        }
        if (output.o(serialDesc) || self.shipmentIdV2 != null) {
            output.i(serialDesc, 23, z1.f88597a, self.shipmentIdV2);
        }
        output.y(serialDesc, 24, self.externalPharmacyItem);
        output.y(serialDesc, 25, self.isRxRequired);
        if (output.o(serialDesc) || self.isKycRequired) {
            output.y(serialDesc, 26, self.isKycRequired);
        }
        if (output.o(serialDesc) || self.rxTag != null) {
            output.i(serialDesc, 27, RxTag$$serializer.INSTANCE, self.rxTag);
        }
        if (output.o(serialDesc) || self.healthTag != null) {
            output.i(serialDesc, 28, HealthTag$$serializer.INSTANCE, self.healthTag);
        }
        if (output.o(serialDesc) || self.defaultTag != null) {
            output.i(serialDesc, 29, lazyArr[29].getF87262a(), self.defaultTag);
        }
        if (output.o(serialDesc) || self.vegClassifier != VegClassifier.INVALID) {
            output.C(serialDesc, 30, lazyArr[30].getF87262a(), self.vegClassifier);
        }
        output.i(serialDesc, 31, lazyArr[31].getF87262a(), self.attributeTags);
        if (output.o(serialDesc) || self.isPrintItem) {
            output.y(serialDesc, 32, self.isPrintItem);
        }
        if (output.o(serialDesc) || self.printAttributes != null) {
            output.i(serialDesc, 33, PrintAttributes$$serializer.INSTANCE, self.printAttributes);
        }
        if (output.o(serialDesc) || self.sla != null) {
            output.i(serialDesc, 34, VariantSla$$serializer.INSTANCE, self.sla);
        }
        if (output.o(serialDesc) || self.instamartProductRating != null) {
            output.i(serialDesc, 35, InstamartProductRating$$serializer.INSTANCE, self.instamartProductRating);
        }
        if (output.o(serialDesc) || self.isWishListed) {
            output.y(serialDesc, 36, self.isWishListed);
        }
        if (output.o(serialDesc) || self.aiAttributeTags != null) {
            output.i(serialDesc, 37, lazyArr[37].getF87262a(), self.aiAttributeTags);
        }
        if (output.o(serialDesc) || self.emiInfo != null) {
            output.i(serialDesc, 38, EmiInfo$$serializer.INSTANCE, self.emiInfo);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.offerPanels, EmptyList.f87280a)) {
            output.C(serialDesc, 39, lazyArr[39].getF87262a(), self.offerPanels);
        }
        if (output.o(serialDesc) || self.offerCallout != null) {
            output.i(serialDesc, 40, lazyArr[40].getF87262a(), self.offerCallout);
        }
        if (output.o(serialDesc) || self.stealDealInfo != null) {
            output.i(serialDesc, 41, StealDealInfo$$serializer.INSTANCE, self.stealDealInfo);
        }
        if (output.o(serialDesc) || self.superCategory != null) {
            output.i(serialDesc, 42, z1.f88597a, self.superCategory);
        }
        if (output.o(serialDesc) || self.obdCallOut != null) {
            output.i(serialDesc, 43, OBDCalloutInfo$$serializer.INSTANCE, self.obdCallOut);
        }
        if (output.o(serialDesc) || self.prebookInfo != null) {
            output.i(serialDesc, 44, PrebookInfo$$serializer.INSTANCE, self.prebookInfo);
        }
        if (output.o(serialDesc) || self.quantityLeftText != null) {
            output.i(serialDesc, 45, z1.f88597a, self.quantityLeftText);
        }
        if (output.o(serialDesc) || self.isSwitchItem) {
            output.y(serialDesc, 46, self.isSwitchItem);
        }
        if (output.o(serialDesc) || self.switchStyleAttributes != null) {
            output.i(serialDesc, 47, SwitchStyleAttributes$$serializer.INSTANCE, self.switchStyleAttributes);
        }
        if (!output.o(serialDesc) && self.styleAttributes == null) {
            return;
        }
        output.i(serialDesc, 48, VariationStyleAttributes$$serializer.INSTANCE, self.styleAttributes);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    public final List<MediaItem> component10() {
        return this.mediaItems;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsListingVariant() {
        return this.isListingVariant;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsSuperSaver() {
        return this.isSuperSaver;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Dimension getDimension() {
        return this.dimension;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final SlotInfo getSlotInfo() {
        return this.slotInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final CartConstraintsInfo getCartConstraintsInfo() {
        return this.cartConstraintsInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Weight getWeightInfo() {
        return this.weightInfo;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getInStock() {
        return this.inStock;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSpinId() {
        return this.spinId;
    }

    public final List<String> component20() {
        return this.couponLessOffers;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getIsStockLimited() {
        return this.isStockLimited;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getShipmentId() {
        return this.shipmentId;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getShortDescription() {
        return this.shortDescription;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getShipmentIdV2() {
        return this.shipmentIdV2;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getExternalPharmacyItem() {
        return this.externalPharmacyItem;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final boolean getIsRxRequired() {
        return this.isRxRequired;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getIsKycRequired() {
        return this.isKycRequired;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final RxTag getRxTag() {
        return this.rxTag;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final HealthTag getHealthTag() {
        return this.healthTag;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    public final List<DefaultTag> component30() {
        return this.defaultTag;
    }

    @NotNull
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final VegClassifier getVegClassifier() {
        return this.vegClassifier;
    }

    public final List<String> component32() {
        return this.attributeTags;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final boolean getIsPrintItem() {
        return this.isPrintItem;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final PrintAttributes getPrintAttributes() {
        return this.printAttributes;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final VariantSla getSla() {
        return this.sla;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final InstamartProductRating getInstamartProductRating() {
        return this.instamartProductRating;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final boolean getIsWishListed() {
        return this.isWishListed;
    }

    public final List<String> component38() {
        return this.aiAttributeTags;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final EmiInfo getEmiInfo() {
        return this.emiInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<OfferPanel> component40() {
        return this.offerPanels;
    }

    public final List<OfferCallout> component41() {
        return this.offerCallout;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final StealDealInfo getStealDealInfo() {
        return this.stealDealInfo;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getSuperCategory() {
        return this.superCategory;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final OBDCalloutInfo getObdCallOut() {
        return this.obdCallOut;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final PrebookInfo getPrebookInfo() {
        return this.prebookInfo;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getQuantityLeftText() {
        return this.quantityLeftText;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final boolean getIsSwitchItem() {
        return this.isSwitchItem;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final SwitchStyleAttributes getSwitchStyleAttributes() {
        return this.switchStyleAttributes;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final VariationStyleAttributes getStyleAttributes() {
        return this.styleAttributes;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getQuantityPrimaryDescription() {
        return this.quantityPrimaryDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getQuantitySecondaryDescription() {
        return this.quantitySecondaryDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSubCategoryType() {
        return this.subCategoryType;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBrandName() {
        return this.brandName;
    }

    @NotNull
    public final List<String> component9() {
        return this.images;
    }

    @NotNull
    public final Variation copy(@NotNull String itemId, @NotNull String spinId, @NotNull String storeId, @NotNull String name, @NotNull String quantityPrimaryDescription, @NotNull String quantitySecondaryDescription, @NotNull String subCategoryType, @NotNull String brandName, @NotNull List<String> images, @NotNull List<MediaItem> mediaItems, boolean isListingVariant, boolean isSuperSaver, @NotNull Price price, @NotNull String category, @NotNull Dimension dimension, @NotNull SlotInfo slotInfo, @NotNull CartConstraintsInfo cartConstraintsInfo, @NotNull Weight weightInfo, boolean inStock, List<String> couponLessOffers, boolean isStockLimited, String shipmentId, String shortDescription, String shipmentIdV2, boolean externalPharmacyItem, boolean isRxRequired, boolean isKycRequired, RxTag rxTag, HealthTag healthTag, List<DefaultTag> defaultTag, @NotNull VegClassifier vegClassifier, List<String> attributeTags, boolean isPrintItem, PrintAttributes printAttributes, VariantSla sla, InstamartProductRating instamartProductRating, boolean isWishListed, List<String> aiAttributeTags, EmiInfo emiInfo, @NotNull List<OfferPanel> offerPanels, List<OfferCallout> offerCallout, StealDealInfo stealDealInfo, String superCategory, OBDCalloutInfo obdCallOut, PrebookInfo prebookInfo, String quantityLeftText, boolean isSwitchItem, SwitchStyleAttributes switchStyleAttributes, VariationStyleAttributes styleAttributes) {
        androidx.compose.ui.unit.a.w(itemId, spinId, storeId, name, quantityPrimaryDescription);
        quantitySecondaryDescription.getClass();
        subCategoryType.getClass();
        brandName.getClass();
        images.getClass();
        mediaItems.getClass();
        price.getClass();
        category.getClass();
        dimension.getClass();
        slotInfo.getClass();
        cartConstraintsInfo.getClass();
        weightInfo.getClass();
        vegClassifier.getClass();
        offerPanels.getClass();
        return new Variation(itemId, spinId, storeId, name, quantityPrimaryDescription, quantitySecondaryDescription, subCategoryType, brandName, images, mediaItems, isListingVariant, isSuperSaver, price, category, dimension, slotInfo, cartConstraintsInfo, weightInfo, inStock, couponLessOffers, isStockLimited, shipmentId, shortDescription, shipmentIdV2, externalPharmacyItem, isRxRequired, isKycRequired, rxTag, healthTag, defaultTag, vegClassifier, attributeTags, isPrintItem, printAttributes, sla, instamartProductRating, isWishListed, aiAttributeTags, emiInfo, offerPanels, offerCallout, stealDealInfo, superCategory, obdCallOut, prebookInfo, quantityLeftText, isSwitchItem, switchStyleAttributes, styleAttributes);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Variation)) {
            return false;
        }
        Variation variation = (Variation) other;
        return Intrinsics.e(this.itemId, variation.itemId) && Intrinsics.e(this.spinId, variation.spinId) && Intrinsics.e(this.storeId, variation.storeId) && Intrinsics.e(this.name, variation.name) && Intrinsics.e(this.quantityPrimaryDescription, variation.quantityPrimaryDescription) && Intrinsics.e(this.quantitySecondaryDescription, variation.quantitySecondaryDescription) && Intrinsics.e(this.subCategoryType, variation.subCategoryType) && Intrinsics.e(this.brandName, variation.brandName) && Intrinsics.e(this.images, variation.images) && Intrinsics.e(this.mediaItems, variation.mediaItems) && this.isListingVariant == variation.isListingVariant && this.isSuperSaver == variation.isSuperSaver && Intrinsics.e(this.price, variation.price) && Intrinsics.e(this.category, variation.category) && Intrinsics.e(this.dimension, variation.dimension) && Intrinsics.e(this.slotInfo, variation.slotInfo) && Intrinsics.e(this.cartConstraintsInfo, variation.cartConstraintsInfo) && Intrinsics.e(this.weightInfo, variation.weightInfo) && this.inStock == variation.inStock && Intrinsics.e(this.couponLessOffers, variation.couponLessOffers) && this.isStockLimited == variation.isStockLimited && Intrinsics.e(this.shipmentId, variation.shipmentId) && Intrinsics.e(this.shortDescription, variation.shortDescription) && Intrinsics.e(this.shipmentIdV2, variation.shipmentIdV2) && this.externalPharmacyItem == variation.externalPharmacyItem && this.isRxRequired == variation.isRxRequired && this.isKycRequired == variation.isKycRequired && Intrinsics.e(this.rxTag, variation.rxTag) && Intrinsics.e(this.healthTag, variation.healthTag) && Intrinsics.e(this.defaultTag, variation.defaultTag) && this.vegClassifier == variation.vegClassifier && Intrinsics.e(this.attributeTags, variation.attributeTags) && this.isPrintItem == variation.isPrintItem && Intrinsics.e(this.printAttributes, variation.printAttributes) && Intrinsics.e(this.sla, variation.sla) && Intrinsics.e(this.instamartProductRating, variation.instamartProductRating) && this.isWishListed == variation.isWishListed && Intrinsics.e(this.aiAttributeTags, variation.aiAttributeTags) && Intrinsics.e(this.emiInfo, variation.emiInfo) && Intrinsics.e(this.offerPanels, variation.offerPanels) && Intrinsics.e(this.offerCallout, variation.offerCallout) && Intrinsics.e(this.stealDealInfo, variation.stealDealInfo) && Intrinsics.e(this.superCategory, variation.superCategory) && Intrinsics.e(this.obdCallOut, variation.obdCallOut) && Intrinsics.e(this.prebookInfo, variation.prebookInfo) && Intrinsics.e(this.quantityLeftText, variation.quantityLeftText) && this.isSwitchItem == variation.isSwitchItem && Intrinsics.e(this.switchStyleAttributes, variation.switchStyleAttributes) && Intrinsics.e(this.styleAttributes, variation.styleAttributes);
    }

    public final List<String> getAiAttributeTags() {
        return this.aiAttributeTags;
    }

    public final List<String> getAttributeTags() {
        return this.attributeTags;
    }

    @NotNull
    public final String getBrandName() {
        return this.brandName;
    }

    @NotNull
    public final CartConstraintsInfo getCartConstraintsInfo() {
        return this.cartConstraintsInfo;
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    public final List<String> getCouponLessOffers() {
        return this.couponLessOffers;
    }

    public final List<DefaultTag> getDefaultTag() {
        return this.defaultTag;
    }

    @NotNull
    public final Dimension getDimension() {
        return this.dimension;
    }

    public final EmiInfo getEmiInfo() {
        return this.emiInfo;
    }

    public final boolean getExternalPharmacyItem() {
        return this.externalPharmacyItem;
    }

    public final HealthTag getHealthTag() {
        return this.healthTag;
    }

    @NotNull
    public final List<String> getImages() {
        return this.images;
    }

    public final boolean getInStock() {
        return this.inStock;
    }

    public final InstamartProductRating getInstamartProductRating() {
        return this.instamartProductRating;
    }

    @NotNull
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    public final List<MediaItem> getMediaItems() {
        return this.mediaItems;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final OBDCalloutInfo getObdCallOut() {
        return this.obdCallOut;
    }

    public final List<OfferCallout> getOfferCallout() {
        return this.offerCallout;
    }

    @NotNull
    public final List<OfferPanel> getOfferPanels() {
        return this.offerPanels;
    }

    public final PrebookInfo getPrebookInfo() {
        return this.prebookInfo;
    }

    @NotNull
    public final Price getPrice() {
        return this.price;
    }

    public final PrintAttributes getPrintAttributes() {
        return this.printAttributes;
    }

    public final String getQuantityLeftText() {
        return this.quantityLeftText;
    }

    @NotNull
    public final String getQuantityPrimaryDescription() {
        return this.quantityPrimaryDescription;
    }

    @NotNull
    public final String getQuantitySecondaryDescription() {
        return this.quantitySecondaryDescription;
    }

    public final RxTag getRxTag() {
        return this.rxTag;
    }

    public final String getShipmentId() {
        return this.shipmentId;
    }

    public final String getShipmentIdV2() {
        return this.shipmentIdV2;
    }

    public final String getShortDescription() {
        return this.shortDescription;
    }

    public final VariantSla getSla() {
        return this.sla;
    }

    @NotNull
    public final SlotInfo getSlotInfo() {
        return this.slotInfo;
    }

    @NotNull
    public final String getSpinId() {
        return this.spinId;
    }

    public final StealDealInfo getStealDealInfo() {
        return this.stealDealInfo;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    public final VariationStyleAttributes getStyleAttributes() {
        return this.styleAttributes;
    }

    @NotNull
    public final String getSubCategoryType() {
        return this.subCategoryType;
    }

    public final String getSuperCategory() {
        return this.superCategory;
    }

    public final SwitchStyleAttributes getSwitchStyleAttributes() {
        return this.switchStyleAttributes;
    }

    @NotNull
    public final VegClassifier getVegClassifier() {
        return this.vegClassifier;
    }

    @NotNull
    public final Weight getWeightInfo() {
        return this.weightInfo;
    }

    public int hashCode() {
        int iC = w.c((this.weightInfo.hashCode() + ((this.cartConstraintsInfo.hashCode() + ((this.slotInfo.hashCode() + ((this.dimension.hashCode() + w.b((this.price.hashCode() + w.c(w.c(l.d(l.d(w.b(w.b(w.b(w.b(w.b(w.b(w.b(this.itemId.hashCode() * 31, 31, this.spinId), 31, this.storeId), 31, this.name), 31, this.quantityPrimaryDescription), 31, this.quantitySecondaryDescription), 31, this.subCategoryType), 31, this.brandName), 31, this.images), 31, this.mediaItems), 31, this.isListingVariant), 31, this.isSuperSaver)) * 31, 31, this.category)) * 31)) * 31)) * 31)) * 31, 31, this.inStock);
        List<String> list = this.couponLessOffers;
        int iC2 = w.c((iC + (list == null ? 0 : list.hashCode())) * 31, 31, this.isStockLimited);
        String str = this.shipmentId;
        int iHashCode = (iC2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shortDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shipmentIdV2;
        int iC3 = w.c(w.c(w.c((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.externalPharmacyItem), 31, this.isRxRequired), 31, this.isKycRequired);
        RxTag rxTag = this.rxTag;
        int iHashCode3 = (iC3 + (rxTag == null ? 0 : rxTag.hashCode())) * 31;
        HealthTag healthTag = this.healthTag;
        int iHashCode4 = (iHashCode3 + (healthTag == null ? 0 : healthTag.hashCode())) * 31;
        List<DefaultTag> list2 = this.defaultTag;
        int iHashCode5 = (this.vegClassifier.hashCode() + ((iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31)) * 31;
        List<String> list3 = this.attributeTags;
        int iC4 = w.c((iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31, 31, this.isPrintItem);
        PrintAttributes printAttributes = this.printAttributes;
        int iHashCode6 = (iC4 + (printAttributes == null ? 0 : printAttributes.hashCode())) * 31;
        VariantSla variantSla = this.sla;
        int iHashCode7 = (iHashCode6 + (variantSla == null ? 0 : variantSla.hashCode())) * 31;
        InstamartProductRating instamartProductRating = this.instamartProductRating;
        int iC5 = w.c((iHashCode7 + (instamartProductRating == null ? 0 : instamartProductRating.hashCode())) * 31, 31, this.isWishListed);
        List<String> list4 = this.aiAttributeTags;
        int iHashCode8 = (iC5 + (list4 == null ? 0 : list4.hashCode())) * 31;
        EmiInfo emiInfo = this.emiInfo;
        int iD = l.d((iHashCode8 + (emiInfo == null ? 0 : emiInfo.hashCode())) * 31, 31, this.offerPanels);
        List<OfferCallout> list5 = this.offerCallout;
        int iHashCode9 = (iD + (list5 == null ? 0 : list5.hashCode())) * 31;
        StealDealInfo stealDealInfo = this.stealDealInfo;
        int iHashCode10 = (iHashCode9 + (stealDealInfo == null ? 0 : stealDealInfo.hashCode())) * 31;
        String str4 = this.superCategory;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        OBDCalloutInfo oBDCalloutInfo = this.obdCallOut;
        int iHashCode12 = (iHashCode11 + (oBDCalloutInfo == null ? 0 : oBDCalloutInfo.hashCode())) * 31;
        PrebookInfo prebookInfo = this.prebookInfo;
        int iHashCode13 = (iHashCode12 + (prebookInfo == null ? 0 : prebookInfo.hashCode())) * 31;
        String str5 = this.quantityLeftText;
        int iC6 = w.c((iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.isSwitchItem);
        SwitchStyleAttributes switchStyleAttributes = this.switchStyleAttributes;
        int iHashCode14 = (iC6 + (switchStyleAttributes == null ? 0 : switchStyleAttributes.hashCode())) * 31;
        VariationStyleAttributes variationStyleAttributes = this.styleAttributes;
        return iHashCode14 + (variationStyleAttributes != null ? variationStyleAttributes.hashCode() : 0);
    }

    public final boolean isKycRequired() {
        return this.isKycRequired;
    }

    public final boolean isListingVariant() {
        return this.isListingVariant;
    }

    public final boolean isPrintItem() {
        return this.isPrintItem;
    }

    public final boolean isRxRequired() {
        return this.isRxRequired;
    }

    public final boolean isStockLimited() {
        return this.isStockLimited;
    }

    public final boolean isSuperSaver() {
        return this.isSuperSaver;
    }

    public final boolean isSwitchItem() {
        return this.isSwitchItem;
    }

    public final boolean isWishListed() {
        return this.isWishListed;
    }

    @NotNull
    public String toString() {
        String str = this.itemId;
        String str2 = this.spinId;
        String str3 = this.storeId;
        String str4 = this.name;
        String str5 = this.quantityPrimaryDescription;
        String str6 = this.quantitySecondaryDescription;
        String str7 = this.subCategoryType;
        String str8 = this.brandName;
        List<String> list = this.images;
        List<MediaItem> list2 = this.mediaItems;
        boolean z = this.isListingVariant;
        boolean z2 = this.isSuperSaver;
        Price price = this.price;
        String str9 = this.category;
        Dimension dimension = this.dimension;
        SlotInfo slotInfo = this.slotInfo;
        CartConstraintsInfo cartConstraintsInfo = this.cartConstraintsInfo;
        Weight weight = this.weightInfo;
        boolean z3 = this.inStock;
        List<String> list3 = this.couponLessOffers;
        boolean z4 = this.isStockLimited;
        String str10 = this.shipmentId;
        String str11 = this.shortDescription;
        String str12 = this.shipmentIdV2;
        boolean z5 = this.externalPharmacyItem;
        boolean z6 = this.isRxRequired;
        boolean z7 = this.isKycRequired;
        RxTag rxTag = this.rxTag;
        HealthTag healthTag = this.healthTag;
        List<DefaultTag> list4 = this.defaultTag;
        VegClassifier vegClassifier = this.vegClassifier;
        List<String> list5 = this.attributeTags;
        boolean z8 = this.isPrintItem;
        PrintAttributes printAttributes = this.printAttributes;
        VariantSla variantSla = this.sla;
        InstamartProductRating instamartProductRating = this.instamartProductRating;
        boolean z9 = this.isWishListed;
        List<String> list6 = this.aiAttributeTags;
        EmiInfo emiInfo = this.emiInfo;
        List<OfferPanel> list7 = this.offerPanels;
        List<OfferCallout> list8 = this.offerCallout;
        StealDealInfo stealDealInfo = this.stealDealInfo;
        String str13 = this.superCategory;
        OBDCalloutInfo oBDCalloutInfo = this.obdCallOut;
        PrebookInfo prebookInfo = this.prebookInfo;
        String str14 = this.quantityLeftText;
        boolean z10 = this.isSwitchItem;
        SwitchStyleAttributes switchStyleAttributes = this.switchStyleAttributes;
        VariationStyleAttributes variationStyleAttributes = this.styleAttributes;
        StringBuilder sbW = w.w("Variation(itemId=", str, ", spinId=", str2, ", storeId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", name=", str4, ", quantityPrimaryDescription=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", quantitySecondaryDescription=", str6, ", subCategoryType=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", brandName=", str8, ", images=");
        com.google.android.gms.internal.ads.a.y(sbW, list, ", mediaItems=", list2, ", isListingVariant=");
        com.airbnb.lottie.compose.a.A(sbW, z, ", isSuperSaver=", z2, ", price=");
        sbW.append(price);
        sbW.append(", category=");
        sbW.append(str9);
        sbW.append(", dimension=");
        sbW.append(dimension);
        sbW.append(", slotInfo=");
        sbW.append(slotInfo);
        sbW.append(", cartConstraintsInfo=");
        sbW.append(cartConstraintsInfo);
        sbW.append(", weightInfo=");
        sbW.append(weight);
        sbW.append(", inStock=");
        com.airbnb.lottie.compose.a.z(sbW, z3, ", couponLessOffers=", list3, ", isStockLimited=");
        androidx.compose.ui.unit.a.B(sbW, z4, ", shipmentId=", str10, ", shortDescription=");
        androidx.compose.ui.unit.a.z(sbW, str11, ", shipmentIdV2=", str12, ", externalPharmacyItem=");
        com.airbnb.lottie.compose.a.A(sbW, z5, ", isRxRequired=", z6, ", isKycRequired=");
        sbW.append(z7);
        sbW.append(", rxTag=");
        sbW.append(rxTag);
        sbW.append(", healthTag=");
        sbW.append(healthTag);
        sbW.append(", defaultTag=");
        sbW.append(list4);
        sbW.append(", vegClassifier=");
        sbW.append(vegClassifier);
        sbW.append(", attributeTags=");
        sbW.append(list5);
        sbW.append(", isPrintItem=");
        sbW.append(z8);
        sbW.append(", printAttributes=");
        sbW.append(printAttributes);
        sbW.append(", sla=");
        sbW.append(variantSla);
        sbW.append(", instamartProductRating=");
        sbW.append(instamartProductRating);
        sbW.append(", isWishListed=");
        com.airbnb.lottie.compose.a.z(sbW, z9, ", aiAttributeTags=", list6, ", emiInfo=");
        sbW.append(emiInfo);
        sbW.append(", offerPanels=");
        sbW.append(list7);
        sbW.append(", offerCallout=");
        sbW.append(list8);
        sbW.append(", stealDealInfo=");
        sbW.append(stealDealInfo);
        sbW.append(", superCategory=");
        sbW.append(str13);
        sbW.append(", obdCallOut=");
        sbW.append(oBDCalloutInfo);
        sbW.append(", prebookInfo=");
        sbW.append(prebookInfo);
        sbW.append(", quantityLeftText=");
        sbW.append(str14);
        sbW.append(", isSwitchItem=");
        sbW.append(z10);
        sbW.append(", switchStyleAttributes=");
        sbW.append(switchStyleAttributes);
        sbW.append(", styleAttributes=");
        sbW.append(variationStyleAttributes);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.itemId);
        dest.writeString(this.spinId);
        dest.writeString(this.storeId);
        dest.writeString(this.name);
        dest.writeString(this.quantityPrimaryDescription);
        dest.writeString(this.quantitySecondaryDescription);
        dest.writeString(this.subCategoryType);
        dest.writeString(this.brandName);
        dest.writeStringList(this.images);
        Iterator itR = x0.r(this.mediaItems, dest);
        while (itR.hasNext()) {
            ((MediaItem) itR.next()).writeToParcel(dest, flags);
        }
        dest.writeInt(this.isListingVariant ? 1 : 0);
        dest.writeInt(this.isSuperSaver ? 1 : 0);
        this.price.writeToParcel(dest, flags);
        dest.writeString(this.category);
        this.dimension.writeToParcel(dest, flags);
        this.slotInfo.writeToParcel(dest, flags);
        this.cartConstraintsInfo.writeToParcel(dest, flags);
        this.weightInfo.writeToParcel(dest, flags);
        dest.writeInt(this.inStock ? 1 : 0);
        dest.writeStringList(this.couponLessOffers);
        dest.writeInt(this.isStockLimited ? 1 : 0);
        dest.writeString(this.shipmentId);
        dest.writeString(this.shortDescription);
        dest.writeString(this.shipmentIdV2);
        dest.writeInt(this.externalPharmacyItem ? 1 : 0);
        dest.writeInt(this.isRxRequired ? 1 : 0);
        dest.writeInt(this.isKycRequired ? 1 : 0);
        RxTag rxTag = this.rxTag;
        if (rxTag == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            rxTag.writeToParcel(dest, flags);
        }
        HealthTag healthTag = this.healthTag;
        if (healthTag == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            healthTag.writeToParcel(dest, flags);
        }
        List<DefaultTag> list = this.defaultTag;
        if (list == null) {
            dest.writeInt(0);
        } else {
            Iterator itN = j4.n(dest, 1, list);
            while (itN.hasNext()) {
                DefaultTag defaultTag = (DefaultTag) itN.next();
                if (defaultTag == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    defaultTag.writeToParcel(dest, flags);
                }
            }
        }
        dest.writeString(this.vegClassifier.name());
        dest.writeStringList(this.attributeTags);
        dest.writeInt(this.isPrintItem ? 1 : 0);
        PrintAttributes printAttributes = this.printAttributes;
        if (printAttributes == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            printAttributes.writeToParcel(dest, flags);
        }
        VariantSla variantSla = this.sla;
        if (variantSla == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            variantSla.writeToParcel(dest, flags);
        }
        InstamartProductRating instamartProductRating = this.instamartProductRating;
        if (instamartProductRating == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            instamartProductRating.writeToParcel(dest, flags);
        }
        dest.writeInt(this.isWishListed ? 1 : 0);
        dest.writeStringList(this.aiAttributeTags);
        EmiInfo emiInfo = this.emiInfo;
        if (emiInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            emiInfo.writeToParcel(dest, flags);
        }
        Iterator itR2 = x0.r(this.offerPanels, dest);
        while (itR2.hasNext()) {
            ((OfferPanel) itR2.next()).writeToParcel(dest, flags);
        }
        List<OfferCallout> list2 = this.offerCallout;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            Iterator itN2 = j4.n(dest, 1, list2);
            while (itN2.hasNext()) {
                ((OfferCallout) itN2.next()).writeToParcel(dest, flags);
            }
        }
        StealDealInfo stealDealInfo = this.stealDealInfo;
        if (stealDealInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stealDealInfo.writeToParcel(dest, flags);
        }
        dest.writeString(this.superCategory);
        OBDCalloutInfo oBDCalloutInfo = this.obdCallOut;
        if (oBDCalloutInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            oBDCalloutInfo.writeToParcel(dest, flags);
        }
        PrebookInfo prebookInfo = this.prebookInfo;
        if (prebookInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            prebookInfo.writeToParcel(dest, flags);
        }
        dest.writeString(this.quantityLeftText);
        dest.writeInt(this.isSwitchItem ? 1 : 0);
        SwitchStyleAttributes switchStyleAttributes = this.switchStyleAttributes;
        if (switchStyleAttributes == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            switchStyleAttributes.writeToParcel(dest, flags);
        }
        VariationStyleAttributes variationStyleAttributes = this.styleAttributes;
        if (variationStyleAttributes == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            variationStyleAttributes.writeToParcel(dest, flags);
        }
    }

    public Variation(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull List<String> list, @NotNull List<MediaItem> list2, boolean z, boolean z2, @NotNull Price price, @NotNull String str9, @NotNull Dimension dimension, @NotNull SlotInfo slotInfo, @NotNull CartConstraintsInfo cartConstraintsInfo, @NotNull Weight weight, boolean z3, List<String> list3, boolean z4, String str10, String str11, String str12, boolean z5, boolean z6, boolean z7, RxTag rxTag, HealthTag healthTag, List<DefaultTag> list4, @NotNull VegClassifier vegClassifier, List<String> list5, boolean z8, PrintAttributes printAttributes, VariantSla variantSla, InstamartProductRating instamartProductRating, boolean z9, List<String> list6, EmiInfo emiInfo, @NotNull List<OfferPanel> list7, List<OfferCallout> list8, StealDealInfo stealDealInfo, String str13, OBDCalloutInfo oBDCalloutInfo, PrebookInfo prebookInfo, String str14, boolean z10, SwitchStyleAttributes switchStyleAttributes, VariationStyleAttributes variationStyleAttributes) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        str8.getClass();
        list.getClass();
        list2.getClass();
        price.getClass();
        str9.getClass();
        dimension.getClass();
        slotInfo.getClass();
        cartConstraintsInfo.getClass();
        weight.getClass();
        vegClassifier.getClass();
        list7.getClass();
        this.itemId = str;
        this.spinId = str2;
        this.storeId = str3;
        this.name = str4;
        this.quantityPrimaryDescription = str5;
        this.quantitySecondaryDescription = str6;
        this.subCategoryType = str7;
        this.brandName = str8;
        this.images = list;
        this.mediaItems = list2;
        this.isListingVariant = z;
        this.isSuperSaver = z2;
        this.price = price;
        this.category = str9;
        this.dimension = dimension;
        this.slotInfo = slotInfo;
        this.cartConstraintsInfo = cartConstraintsInfo;
        this.weightInfo = weight;
        this.inStock = z3;
        this.couponLessOffers = list3;
        this.isStockLimited = z4;
        this.shipmentId = str10;
        this.shortDescription = str11;
        this.shipmentIdV2 = str12;
        this.externalPharmacyItem = z5;
        this.isRxRequired = z6;
        this.isKycRequired = z7;
        this.rxTag = rxTag;
        this.healthTag = healthTag;
        this.defaultTag = list4;
        this.vegClassifier = vegClassifier;
        this.attributeTags = list5;
        this.isPrintItem = z8;
        this.printAttributes = printAttributes;
        this.sla = variantSla;
        this.instamartProductRating = instamartProductRating;
        this.isWishListed = z9;
        this.aiAttributeTags = list6;
        this.emiInfo = emiInfo;
        this.offerPanels = list7;
        this.offerCallout = list8;
        this.stealDealInfo = stealDealInfo;
        this.superCategory = str13;
        this.obdCallOut = oBDCalloutInfo;
        this.prebookInfo = prebookInfo;
        this.quantityLeftText = str14;
        this.isSwitchItem = z10;
        this.switchStyleAttributes = switchStyleAttributes;
        this.styleAttributes = variationStyleAttributes;
    }

    public Variation(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, List list2, boolean z, boolean z2, Price price, String str9, Dimension dimension, SlotInfo slotInfo, CartConstraintsInfo cartConstraintsInfo, Weight weight, boolean z3, List list3, boolean z4, String str10, String str11, String str12, boolean z5, boolean z6, boolean z7, RxTag rxTag, HealthTag healthTag, List list4, VegClassifier vegClassifier, List list5, boolean z8, PrintAttributes printAttributes, VariantSla variantSla, InstamartProductRating instamartProductRating, boolean z9, List list6, EmiInfo emiInfo, List list7, List list8, StealDealInfo stealDealInfo, String str13, OBDCalloutInfo oBDCalloutInfo, PrebookInfo prebookInfo, String str14, boolean z10, SwitchStyleAttributes switchStyleAttributes, VariationStyleAttributes variationStyleAttributes, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, list, list2, z, z2, price, str9, dimension, slotInfo, cartConstraintsInfo, weight, z3, list3, z4, (i2 & 2097152) != 0 ? null : str10, (i2 & 4194304) != 0 ? null : str11, (i2 & 8388608) != 0 ? null : str12, z5, z6, (i2 & 67108864) != 0 ? false : z7, (i2 & 134217728) != 0 ? null : rxTag, (i2 & 268435456) != 0 ? null : healthTag, (i2 & 536870912) != 0 ? null : list4, (i2 & 1073741824) != 0 ? VegClassifier.INVALID : vegClassifier, list5, (i3 & 1) != 0 ? false : z8, (i3 & 2) != 0 ? null : printAttributes, (i3 & 4) != 0 ? null : variantSla, (i3 & 8) != 0 ? null : instamartProductRating, (i3 & 16) != 0 ? false : z9, (i3 & 32) != 0 ? null : list6, (i3 & 64) != 0 ? null : emiInfo, (i3 & 128) != 0 ? EmptyList.f87280a : list7, (i3 & 256) != 0 ? null : list8, (i3 & 512) != 0 ? null : stealDealInfo, (i3 & 1024) != 0 ? null : str13, (i3 & Barcode.FORMAT_PDF417) != 0 ? null : oBDCalloutInfo, (i3 & 4096) != 0 ? null : prebookInfo, (i3 & 8192) != 0 ? null : str14, (i3 & 16384) != 0 ? false : z10, (32768 & i3) != 0 ? null : switchStyleAttributes, (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : variationStyleAttributes);
    }
}
