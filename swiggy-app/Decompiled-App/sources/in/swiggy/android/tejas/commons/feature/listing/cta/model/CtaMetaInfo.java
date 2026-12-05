package in.swiggy.android.tejas.commons.feature.listing.cta.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.systemcheck.tools.c;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.a;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\b\u0087\b\u0018\u0000 }2\u00020\u0001:\u0002~}Bù\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 Bé\u0001\b\u0010\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b\u001f\u0010%J\r\u0010&\u001a\u00020!¢\u0006\u0004\b&\u0010'J\u001d\u0010,\u001a\u00020+2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020!¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b4\u00103J\u0012\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b5\u00103J\u0012\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b6\u00103J\u0012\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b7\u00103J\u0012\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b8\u00103J\u0012\u00109\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b;\u00103J\u0012\u0010<\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b<\u0010=J\u0012\u0010>\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b>\u0010?J\u0018\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0018\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\bB\u0010AJ\u0012\u0010C\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bC\u0010DJ\u0012\u0010E\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\bE\u0010FJ\u0012\u0010G\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\bG\u0010HJ\u0018\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\bI\u0010AJ\u0010\u0010J\u001a\u00020\u001dHÆ\u0003¢\u0006\u0004\bJ\u0010KJ\u0082\u0002\u0010L\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00132\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00132\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00132\b\b\u0002\u0010\u001e\u001a\u00020\u001dHÆ\u0001¢\u0006\u0004\bL\u0010MJ\u0010\u0010N\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\bN\u00103J\u0010\u0010O\u001a\u00020!HÖ\u0001¢\u0006\u0004\bO\u0010'J\u001a\u0010R\u001a\u00020\u00022\b\u0010Q\u001a\u0004\u0018\u00010PHÖ\u0003¢\u0006\u0004\bR\u0010SJ'\u0010[\u001a\u00020+2\u0006\u0010T\u001a\u00020\u00002\u0006\u0010V\u001a\u00020U2\u0006\u0010X\u001a\u00020WH\u0001¢\u0006\u0004\bY\u0010ZR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\\\u001a\u0004\b]\u0010/R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010^\u001a\u0004\b_\u00101R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010`\u001a\u0004\ba\u00103R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010`\u001a\u0004\bb\u00103R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010`\u001a\u0004\bc\u00103R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010`\u001a\u0004\bd\u00103R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010`\u001a\u0004\be\u00103R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010`\u001a\u0004\bf\u00103R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010g\u001a\u0004\bh\u0010:R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010`\u001a\u0004\bi\u00103R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010j\u001a\u0004\bk\u0010=R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010l\u001a\u0004\bm\u0010?R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010n\u001a\u0004\bo\u0010AR\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010n\u001a\u0004\bp\u0010AR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010q\u001a\u0004\br\u0010DR\"\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010s\u0012\u0004\bu\u0010v\u001a\u0004\bt\u0010FR\"\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010w\u0012\u0004\by\u0010v\u001a\u0004\bx\u0010HR\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u001c\u0010n\u001a\u0004\bz\u0010AR\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010{\u001a\u0004\b|\u0010K¨\u0006\u007f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo;", "Landroid/os/Parcelable;", "", "floating", "underlined", "", "ctaBgColor", "ctaBorderColor", "ctaTextColor", "ctaSubTextColor", "ctaBgImage", "ctaImage", "", "loaderTimer", "lottieUrl", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "paddingInfo", "", "aspectRatio", "", "leadingAssetIds", "backgroundGradientColors", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "ctaTextFont", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, "requestContext", "Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaPresentation;", "ctaPresentation", "<init>", "(Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;Ljava/lang/Float;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaPresentation;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;Ljava/lang/Float;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaPresentation;Lkotlinx/serialization/internal/u1;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/Boolean;", "component2", "()Z", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "component7", "component8", "component9", "()Ljava/lang/Long;", "component10", "component11", "()Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "component12", "()Ljava/lang/Float;", "component13", "()Ljava/util/List;", "component14", "component15", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "component16", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "component17", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "component18", "component19", "()Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaPresentation;", "copy", "(Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;Ljava/lang/Float;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaPresentation;)Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "write$Self$tejas", "(Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/Boolean;", "getFloating", "Z", "getUnderlined", "Ljava/lang/String;", "getCtaBgColor", "getCtaBorderColor", "getCtaTextColor", "getCtaSubTextColor", "getCtaBgImage", "getCtaImage", "Ljava/lang/Long;", "getLoaderTimer", "getLottieUrl", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "getPaddingInfo", "Ljava/lang/Float;", "getAspectRatio", "Ljava/util/List;", "getLeadingAssetIds", "getBackgroundGradientColors", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "getCtaTextFont", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getCornerRadius", "getCornerRadius$annotations", "()V", "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "getHeight", "getHeight$annotations", "getRequestContext", "Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaPresentation;", "getCtaPresentation", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CtaMetaInfo implements Parcelable {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;
    private final Float aspectRatio;
    private final List<String> backgroundGradientColors;
    private final CornerRadius cornerRadius;
    private final String ctaBgColor;
    private final String ctaBgImage;
    private final String ctaBorderColor;
    private final String ctaImage;

    @NotNull
    private final CtaPresentation ctaPresentation;
    private final String ctaSubTextColor;
    private final String ctaTextColor;
    private final LabelFont ctaTextFont;
    private final Boolean floating;
    private final Dimension height;
    private final List<String> leadingAssetIds;
    private final Long loaderTimer;
    private final String lottieUrl;
    private final PaddingInfo paddingInfo;
    private final List<String> requestContext;
    private final boolean underlined;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<CtaMetaInfo> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return CtaMetaInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<CtaMetaInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        public final CtaMetaInfo createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Float fValueOf;
            CornerRadius cornerRadiusCreateFromParcel;
            parcel.getClass();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            boolean z = parcel.readInt() != 0;
            String string = parcel.readString();
            Boolean bool = boolValueOf;
            boolean z2 = z;
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            String string7 = parcel.readString();
            PaddingInfo paddingInfo = (PaddingInfo) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                fValueOf = null;
                cornerRadiusCreateFromParcel = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
                cornerRadiusCreateFromParcel = null;
            }
            Long l2 = lValueOf;
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            Float f2 = fValueOf;
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            Object objValueOf = parcel.readInt() == 0 ? cornerRadiusCreateFromParcel : LabelFont.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                cornerRadiusCreateFromParcel = CornerRadius.CREATOR.createFromParcel(parcel);
            }
            return new CtaMetaInfo(bool, z2, string, string2, string3, string4, string5, string6, l2, string7, paddingInfo, f2, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, objValueOf, cornerRadiusCreateFromParcel, parcel.readInt() == 0 ? null : Dimension.CREATOR.createFromParcel(parcel), parcel.createStringArrayList(), CtaPresentation.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CtaMetaInfo[] newArray(int i2) {
            return new CtaMetaInfo[i2];
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new c(9)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new c(10)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new c(11)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new c(12)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new c(13)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new c(14)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new c(15))};
    }

    public /* synthetic */ CtaMetaInfo(Boolean bool, boolean z, String str, String str2, String str3, String str4, String str5, String str6, Long l2, String str7, PaddingInfo paddingInfo, Float f2, List list, List list2, LabelFont labelFont, CornerRadius cornerRadius, Dimension dimension, List list3, CtaPresentation ctaPresentation, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : bool, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : str5, (i2 & 128) != 0 ? null : str6, (i2 & 256) != 0 ? null : l2, (i2 & 512) != 0 ? null : str7, (i2 & 1024) != 0 ? null : paddingInfo, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : f2, (i2 & 4096) != 0 ? null : list, (i2 & 8192) != 0 ? null : list2, (i2 & 16384) != 0 ? null : labelFont, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : cornerRadius, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : dimension, (i2 & 131072) != 0 ? null : list3, (i2 & 262144) != 0 ? CtaPresentation.INVALID : ctaPresentation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return LabelFont.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new a(q.a(CornerRadius.class), (KSerializer) null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new a(q.a(Dimension.class), (KSerializer) null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return CtaPresentation.INSTANCE.serializer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CtaMetaInfo copy$default(CtaMetaInfo ctaMetaInfo, Boolean bool, boolean z, String str, String str2, String str3, String str4, String str5, String str6, Long l2, String str7, PaddingInfo paddingInfo, Float f2, List list, List list2, LabelFont labelFont, CornerRadius cornerRadius, Dimension dimension, List list3, CtaPresentation ctaPresentation, int i2, Object obj) {
        CtaPresentation ctaPresentation2;
        List list4;
        Boolean bool2 = (i2 & 1) != 0 ? ctaMetaInfo.floating : bool;
        boolean z2 = (i2 & 2) != 0 ? ctaMetaInfo.underlined : z;
        String str8 = (i2 & 4) != 0 ? ctaMetaInfo.ctaBgColor : str;
        String str9 = (i2 & 8) != 0 ? ctaMetaInfo.ctaBorderColor : str2;
        String str10 = (i2 & 16) != 0 ? ctaMetaInfo.ctaTextColor : str3;
        String str11 = (i2 & 32) != 0 ? ctaMetaInfo.ctaSubTextColor : str4;
        String str12 = (i2 & 64) != 0 ? ctaMetaInfo.ctaBgImage : str5;
        String str13 = (i2 & 128) != 0 ? ctaMetaInfo.ctaImage : str6;
        Long l3 = (i2 & 256) != 0 ? ctaMetaInfo.loaderTimer : l2;
        String str14 = (i2 & 512) != 0 ? ctaMetaInfo.lottieUrl : str7;
        PaddingInfo paddingInfo2 = (i2 & 1024) != 0 ? ctaMetaInfo.paddingInfo : paddingInfo;
        Float f3 = (i2 & Barcode.FORMAT_PDF417) != 0 ? ctaMetaInfo.aspectRatio : f2;
        List list5 = (i2 & 4096) != 0 ? ctaMetaInfo.leadingAssetIds : list;
        List list6 = (i2 & 8192) != 0 ? ctaMetaInfo.backgroundGradientColors : list2;
        Boolean bool3 = bool2;
        LabelFont labelFont2 = (i2 & 16384) != 0 ? ctaMetaInfo.ctaTextFont : labelFont;
        CornerRadius cornerRadius2 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ctaMetaInfo.cornerRadius : cornerRadius;
        Dimension dimension2 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ctaMetaInfo.height : dimension;
        List list7 = (i2 & 131072) != 0 ? ctaMetaInfo.requestContext : list3;
        if ((i2 & 262144) != 0) {
            list4 = list7;
            ctaPresentation2 = ctaMetaInfo.ctaPresentation;
        } else {
            ctaPresentation2 = ctaPresentation;
            list4 = list7;
        }
        return ctaMetaInfo.copy(bool3, z2, str8, str9, str10, str11, str12, str13, l3, str14, paddingInfo2, f3, list5, list6, labelFont2, cornerRadius2, dimension2, list4, ctaPresentation2);
    }

    public static /* synthetic */ void getCornerRadius$annotations() {
    }

    public static /* synthetic */ void getHeight$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(CtaMetaInfo self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || self.floating != null) {
            output.i(serialDesc, 0, h.f88527a, self.floating);
        }
        if (output.o(serialDesc) || self.underlined) {
            output.y(serialDesc, 1, self.underlined);
        }
        if (output.o(serialDesc) || self.ctaBgColor != null) {
            output.i(serialDesc, 2, z1.f88597a, self.ctaBgColor);
        }
        if (output.o(serialDesc) || self.ctaBorderColor != null) {
            output.i(serialDesc, 3, z1.f88597a, self.ctaBorderColor);
        }
        if (output.o(serialDesc) || self.ctaTextColor != null) {
            output.i(serialDesc, 4, z1.f88597a, self.ctaTextColor);
        }
        if (output.o(serialDesc) || self.ctaSubTextColor != null) {
            output.i(serialDesc, 5, z1.f88597a, self.ctaSubTextColor);
        }
        if (output.o(serialDesc) || self.ctaBgImage != null) {
            output.i(serialDesc, 6, z1.f88597a, self.ctaBgImage);
        }
        if (output.o(serialDesc) || self.ctaImage != null) {
            output.i(serialDesc, 7, z1.f88597a, self.ctaImage);
        }
        if (output.o(serialDesc) || self.loaderTimer != null) {
            output.i(serialDesc, 8, v0.f88578a, self.loaderTimer);
        }
        if (output.o(serialDesc) || self.lottieUrl != null) {
            output.i(serialDesc, 9, z1.f88597a, self.lottieUrl);
        }
        if (output.o(serialDesc) || self.paddingInfo != null) {
            output.i(serialDesc, 10, PaddingInfo.a.INSTANCE, self.paddingInfo);
        }
        if (output.o(serialDesc) || self.aspectRatio != null) {
            output.i(serialDesc, 11, e0.f88518a, self.aspectRatio);
        }
        if (output.o(serialDesc) || self.leadingAssetIds != null) {
            output.i(serialDesc, 12, lazyArr[12].getF87262a(), self.leadingAssetIds);
        }
        if (output.o(serialDesc) || self.backgroundGradientColors != null) {
            output.i(serialDesc, 13, lazyArr[13].getF87262a(), self.backgroundGradientColors);
        }
        if (output.o(serialDesc) || self.ctaTextFont != null) {
            output.i(serialDesc, 14, lazyArr[14].getF87262a(), self.ctaTextFont);
        }
        if (output.o(serialDesc) || self.cornerRadius != null) {
            output.i(serialDesc, 15, lazyArr[15].getF87262a(), self.cornerRadius);
        }
        if (output.o(serialDesc) || self.height != null) {
            output.i(serialDesc, 16, lazyArr[16].getF87262a(), self.height);
        }
        if (output.o(serialDesc) || self.requestContext != null) {
            output.i(serialDesc, 17, lazyArr[17].getF87262a(), self.requestContext);
        }
        if (!output.o(serialDesc) && self.ctaPresentation == CtaPresentation.INVALID) {
            return;
        }
        output.C(serialDesc, 18, lazyArr[18].getF87262a(), self.ctaPresentation);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getFloating() {
        return this.floating;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final PaddingInfo getPaddingInfo() {
        return this.paddingInfo;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Float getAspectRatio() {
        return this.aspectRatio;
    }

    public final List<String> component13() {
        return this.leadingAssetIds;
    }

    public final List<String> component14() {
        return this.backgroundGradientColors;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final LabelFont getCtaTextFont() {
        return this.ctaTextFont;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Dimension getHeight() {
        return this.height;
    }

    public final List<String> component18() {
        return this.requestContext;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final CtaPresentation getCtaPresentation() {
        return this.ctaPresentation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUnderlined() {
        return this.underlined;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCtaBgColor() {
        return this.ctaBgColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCtaBorderColor() {
        return this.ctaBorderColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCtaTextColor() {
        return this.ctaTextColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCtaSubTextColor() {
        return this.ctaSubTextColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCtaBgImage() {
        return this.ctaBgImage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCtaImage() {
        return this.ctaImage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getLoaderTimer() {
        return this.loaderTimer;
    }

    @NotNull
    public final CtaMetaInfo copy(Boolean floating, boolean underlined, String ctaBgColor, String ctaBorderColor, String ctaTextColor, String ctaSubTextColor, String ctaBgImage, String ctaImage, Long loaderTimer, String lottieUrl, PaddingInfo paddingInfo, Float aspectRatio, List<String> leadingAssetIds, List<String> backgroundGradientColors, LabelFont ctaTextFont, CornerRadius cornerRadius, Dimension height, List<String> requestContext, @NotNull CtaPresentation ctaPresentation) {
        ctaPresentation.getClass();
        return new CtaMetaInfo(floating, underlined, ctaBgColor, ctaBorderColor, ctaTextColor, ctaSubTextColor, ctaBgImage, ctaImage, loaderTimer, lottieUrl, paddingInfo, aspectRatio, leadingAssetIds, backgroundGradientColors, ctaTextFont, cornerRadius, height, requestContext, ctaPresentation);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaMetaInfo)) {
            return false;
        }
        CtaMetaInfo ctaMetaInfo = (CtaMetaInfo) other;
        return Intrinsics.e(this.floating, ctaMetaInfo.floating) && this.underlined == ctaMetaInfo.underlined && Intrinsics.e(this.ctaBgColor, ctaMetaInfo.ctaBgColor) && Intrinsics.e(this.ctaBorderColor, ctaMetaInfo.ctaBorderColor) && Intrinsics.e(this.ctaTextColor, ctaMetaInfo.ctaTextColor) && Intrinsics.e(this.ctaSubTextColor, ctaMetaInfo.ctaSubTextColor) && Intrinsics.e(this.ctaBgImage, ctaMetaInfo.ctaBgImage) && Intrinsics.e(this.ctaImage, ctaMetaInfo.ctaImage) && Intrinsics.e(this.loaderTimer, ctaMetaInfo.loaderTimer) && Intrinsics.e(this.lottieUrl, ctaMetaInfo.lottieUrl) && Intrinsics.e(this.paddingInfo, ctaMetaInfo.paddingInfo) && Intrinsics.e(this.aspectRatio, ctaMetaInfo.aspectRatio) && Intrinsics.e(this.leadingAssetIds, ctaMetaInfo.leadingAssetIds) && Intrinsics.e(this.backgroundGradientColors, ctaMetaInfo.backgroundGradientColors) && this.ctaTextFont == ctaMetaInfo.ctaTextFont && Intrinsics.e(this.cornerRadius, ctaMetaInfo.cornerRadius) && Intrinsics.e(this.height, ctaMetaInfo.height) && Intrinsics.e(this.requestContext, ctaMetaInfo.requestContext) && this.ctaPresentation == ctaMetaInfo.ctaPresentation;
    }

    public final Float getAspectRatio() {
        return this.aspectRatio;
    }

    public final List<String> getBackgroundGradientColors() {
        return this.backgroundGradientColors;
    }

    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    public final String getCtaBgColor() {
        return this.ctaBgColor;
    }

    public final String getCtaBgImage() {
        return this.ctaBgImage;
    }

    public final String getCtaBorderColor() {
        return this.ctaBorderColor;
    }

    public final String getCtaImage() {
        return this.ctaImage;
    }

    @NotNull
    public final CtaPresentation getCtaPresentation() {
        return this.ctaPresentation;
    }

    public final String getCtaSubTextColor() {
        return this.ctaSubTextColor;
    }

    public final String getCtaTextColor() {
        return this.ctaTextColor;
    }

    public final LabelFont getCtaTextFont() {
        return this.ctaTextFont;
    }

    public final Boolean getFloating() {
        return this.floating;
    }

    public final Dimension getHeight() {
        return this.height;
    }

    public final List<String> getLeadingAssetIds() {
        return this.leadingAssetIds;
    }

    public final Long getLoaderTimer() {
        return this.loaderTimer;
    }

    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    public final PaddingInfo getPaddingInfo() {
        return this.paddingInfo;
    }

    public final List<String> getRequestContext() {
        return this.requestContext;
    }

    public final boolean getUnderlined() {
        return this.underlined;
    }

    public int hashCode() {
        Boolean bool = this.floating;
        int iC = w.c((bool == null ? 0 : bool.hashCode()) * 31, 31, this.underlined);
        String str = this.ctaBgColor;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ctaBorderColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ctaTextColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ctaSubTextColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ctaBgImage;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ctaImage;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l2 = this.loaderTimer;
        int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str7 = this.lottieUrl;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        PaddingInfo paddingInfo = this.paddingInfo;
        int iHashCode9 = (iHashCode8 + (paddingInfo == null ? 0 : paddingInfo.hashCode())) * 31;
        Float f2 = this.aspectRatio;
        int iHashCode10 = (iHashCode9 + (f2 == null ? 0 : f2.hashCode())) * 31;
        List<String> list = this.leadingAssetIds;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.backgroundGradientColors;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        LabelFont labelFont = this.ctaTextFont;
        int iHashCode13 = (iHashCode12 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        CornerRadius cornerRadius = this.cornerRadius;
        int iHashCode14 = (iHashCode13 + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        Dimension dimension = this.height;
        int iHashCode15 = (iHashCode14 + (dimension == null ? 0 : dimension.hashCode())) * 31;
        List<String> list3 = this.requestContext;
        return this.ctaPresentation.hashCode() + ((iHashCode15 + (list3 != null ? list3.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        Boolean bool = this.floating;
        boolean z = this.underlined;
        String str = this.ctaBgColor;
        String str2 = this.ctaBorderColor;
        String str3 = this.ctaTextColor;
        String str4 = this.ctaSubTextColor;
        String str5 = this.ctaBgImage;
        String str6 = this.ctaImage;
        Long l2 = this.loaderTimer;
        String str7 = this.lottieUrl;
        PaddingInfo paddingInfo = this.paddingInfo;
        Float f2 = this.aspectRatio;
        List<String> list = this.leadingAssetIds;
        List<String> list2 = this.backgroundGradientColors;
        LabelFont labelFont = this.ctaTextFont;
        CornerRadius cornerRadius = this.cornerRadius;
        Dimension dimension = this.height;
        List<String> list3 = this.requestContext;
        CtaPresentation ctaPresentation = this.ctaPresentation;
        StringBuilder sb = new StringBuilder("CtaMetaInfo(floating=");
        sb.append(bool);
        sb.append(", underlined=");
        sb.append(z);
        sb.append(", ctaBgColor=");
        androidx.compose.ui.unit.a.z(sb, str, ", ctaBorderColor=", str2, ", ctaTextColor=");
        androidx.compose.ui.unit.a.z(sb, str3, ", ctaSubTextColor=", str4, ", ctaBgImage=");
        androidx.compose.ui.unit.a.z(sb, str5, ", ctaImage=", str6, ", loaderTimer=");
        sb.append(l2);
        sb.append(", lottieUrl=");
        sb.append(str7);
        sb.append(", paddingInfo=");
        sb.append(paddingInfo);
        sb.append(", aspectRatio=");
        sb.append(f2);
        sb.append(", leadingAssetIds=");
        com.google.android.gms.internal.ads.a.y(sb, list, ", backgroundGradientColors=", list2, ", ctaTextFont=");
        sb.append(labelFont);
        sb.append(", cornerRadius=");
        sb.append(cornerRadius);
        sb.append(", height=");
        sb.append(dimension);
        sb.append(", requestContext=");
        sb.append(list3);
        sb.append(", ctaPresentation=");
        sb.append(ctaPresentation);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        Boolean bool = this.floating;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            x0.s(dest, 1, bool);
        }
        dest.writeInt(this.underlined ? 1 : 0);
        dest.writeString(this.ctaBgColor);
        dest.writeString(this.ctaBorderColor);
        dest.writeString(this.ctaTextColor);
        dest.writeString(this.ctaSubTextColor);
        dest.writeString(this.ctaBgImage);
        dest.writeString(this.ctaImage);
        Long l2 = this.loaderTimer;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            o6.t(dest, 1, l2);
        }
        dest.writeString(this.lottieUrl);
        dest.writeSerializable(this.paddingInfo);
        Float f2 = this.aspectRatio;
        if (f2 == null) {
            dest.writeInt(0);
        } else {
            n0.y(dest, 1, f2);
        }
        dest.writeStringList(this.leadingAssetIds);
        dest.writeStringList(this.backgroundGradientColors);
        LabelFont labelFont = this.ctaTextFont;
        if (labelFont == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(labelFont.name());
        }
        CornerRadius cornerRadius = this.cornerRadius;
        if (cornerRadius == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cornerRadius.writeToParcel(dest, flags);
        }
        Dimension dimension = this.height;
        if (dimension == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dimension.writeToParcel(dest, flags);
        }
        dest.writeStringList(this.requestContext);
        dest.writeString(this.ctaPresentation.name());
    }

    public /* synthetic */ CtaMetaInfo(int i2, Boolean bool, boolean z, String str, String str2, String str3, String str4, String str5, String str6, Long l2, String str7, PaddingInfo paddingInfo, Float f2, List list, List list2, LabelFont labelFont, CornerRadius cornerRadius, Dimension dimension, List list3, CtaPresentation ctaPresentation, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.floating = null;
        } else {
            this.floating = bool;
        }
        if ((i2 & 2) == 0) {
            this.underlined = false;
        } else {
            this.underlined = z;
        }
        if ((i2 & 4) == 0) {
            this.ctaBgColor = null;
        } else {
            this.ctaBgColor = str;
        }
        if ((i2 & 8) == 0) {
            this.ctaBorderColor = null;
        } else {
            this.ctaBorderColor = str2;
        }
        if ((i2 & 16) == 0) {
            this.ctaTextColor = null;
        } else {
            this.ctaTextColor = str3;
        }
        if ((i2 & 32) == 0) {
            this.ctaSubTextColor = null;
        } else {
            this.ctaSubTextColor = str4;
        }
        if ((i2 & 64) == 0) {
            this.ctaBgImage = null;
        } else {
            this.ctaBgImage = str5;
        }
        if ((i2 & 128) == 0) {
            this.ctaImage = null;
        } else {
            this.ctaImage = str6;
        }
        if ((i2 & 256) == 0) {
            this.loaderTimer = null;
        } else {
            this.loaderTimer = l2;
        }
        if ((i2 & 512) == 0) {
            this.lottieUrl = null;
        } else {
            this.lottieUrl = str7;
        }
        if ((i2 & 1024) == 0) {
            this.paddingInfo = null;
        } else {
            this.paddingInfo = paddingInfo;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.aspectRatio = null;
        } else {
            this.aspectRatio = f2;
        }
        if ((i2 & 4096) == 0) {
            this.leadingAssetIds = null;
        } else {
            this.leadingAssetIds = list;
        }
        if ((i2 & 8192) == 0) {
            this.backgroundGradientColors = null;
        } else {
            this.backgroundGradientColors = list2;
        }
        if ((i2 & 16384) == 0) {
            this.ctaTextFont = null;
        } else {
            this.ctaTextFont = labelFont;
        }
        if ((32768 & i2) == 0) {
            this.cornerRadius = null;
        } else {
            this.cornerRadius = cornerRadius;
        }
        if ((65536 & i2) == 0) {
            this.height = null;
        } else {
            this.height = dimension;
        }
        if ((131072 & i2) == 0) {
            this.requestContext = null;
        } else {
            this.requestContext = list3;
        }
        this.ctaPresentation = (i2 & 262144) == 0 ? CtaPresentation.INVALID : ctaPresentation;
    }

    public CtaMetaInfo(Boolean bool, boolean z, String str, String str2, String str3, String str4, String str5, String str6, Long l2, String str7, PaddingInfo paddingInfo, Float f2, List<String> list, List<String> list2, LabelFont labelFont, CornerRadius cornerRadius, Dimension dimension, List<String> list3, @NotNull CtaPresentation ctaPresentation) {
        ctaPresentation.getClass();
        this.floating = bool;
        this.underlined = z;
        this.ctaBgColor = str;
        this.ctaBorderColor = str2;
        this.ctaTextColor = str3;
        this.ctaSubTextColor = str4;
        this.ctaBgImage = str5;
        this.ctaImage = str6;
        this.loaderTimer = l2;
        this.lottieUrl = str7;
        this.paddingInfo = paddingInfo;
        this.aspectRatio = f2;
        this.leadingAssetIds = list;
        this.backgroundGradientColors = list2;
        this.ctaTextFont = labelFont;
        this.cornerRadius = cornerRadius;
        this.height = dimension;
        this.requestContext = list3;
        this.ctaPresentation = ctaPresentation;
    }

    public CtaMetaInfo() {
        this((Boolean) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Long) null, (String) null, (PaddingInfo) null, (Float) null, (List) null, (List) null, (LabelFont) null, (CornerRadius) null, (Dimension) null, (List) null, (CtaPresentation) null, 524287, (DefaultConstructorMarker) null);
    }
}
