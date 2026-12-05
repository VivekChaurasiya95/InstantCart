package com.swiggy.presentation.food.v2;

import com.appsflyer.attribution.RequestError;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.HelpCard;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import com.swiggy.ordercategoryservice.v1.RestaurantCategory;
import com.swiggy.rng.growth.offersfoodbusiness.v1.AggregatedDiscountInfoV3;
import com.swiggy.rng.growth.offersfoodbusiness.v1.AggregatedDiscountInfoV4;
import com.swiggy.rng.growth.offersfoodbusiness.v1.LoyaltyDiscoverPresentationInfo;
import com.swiggy.sand.badges.v1.BadgesEntityResponse;
import com.swiggy.storefront.checkout.foodbl.v1.DiscoverCartOrderabilityResponse;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000ý\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0003\bý\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002Ï\u0003B\u0088\r\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\b\b\u0002\u0010'\u001a\u00020\u0014\u0012\b\b\u0002\u0010(\u001a\u00020\u0014\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u0010\u0012\b\b\u0002\u0010-\u001a\u00020\u0003\u0012\b\b\u0002\u0010.\u001a\u00020\u0014\u0012\b\b\u0002\u0010/\u001a\u00020\u0014\u0012\b\b\u0002\u00100\u001a\u00020\u0003\u0012\b\b\u0002\u00101\u001a\u00020\u0003\u0012\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u0002020\u0010\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u0012\b\b\u0002\u00106\u001a\u00020\u0014\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\b\b\u0002\u00109\u001a\u00020\u0014\u0012\b\b\u0002\u0010:\u001a\u00020\u0014\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;\u0012\b\b\u0002\u0010=\u001a\u00020\u0003\u0012\b\b\u0002\u0010>\u001a\u00020\u0003\u0012\b\b\u0002\u0010?\u001a\u00020\u0014\u0012\u000e\b\u0002\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u0010\u0012\b\b\u0002\u0010B\u001a\u00020\u0003\u0012\b\b\u0002\u0010D\u001a\u00020C\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010F\u001a\u00020\u0014\u0012\b\b\u0002\u0010G\u001a\u00020\u0003\u0012\b\b\u0002\u0010H\u001a\u00020\u0003\u0012\b\b\u0002\u0010I\u001a\u00020\u0003\u0012\b\b\u0002\u0010J\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010L\u001a\b\u0012\u0004\u0012\u00020K0\u0010\u0012\b\b\u0002\u0010M\u001a\u00020\u0014\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010N\u0012\u000e\b\u0002\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0\u0010\u0012\u000e\b\u0002\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u0010\u0012\u000e\b\u0002\u0010U\u001a\b\u0012\u0004\u0012\u00020T0\u0010\u0012\u000e\b\u0002\u0010W\u001a\b\u0012\u0004\u0012\u00020V0\u0010\u0012\u0014\b\u0002\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020Y0X\u0012\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010[\u0012\b\b\u0002\u0010]\u001a\u00020\u0003\u0012\n\b\u0002\u0010_\u001a\u0004\u0018\u00010^\u0012\n\b\u0002\u0010a\u001a\u0004\u0018\u00010`\u0012\n\b\u0002\u0010c\u001a\u0004\u0018\u00010b\u0012\b\b\u0002\u0010e\u001a\u00020d\u0012\b\b\u0002\u0010f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010h\u001a\b\u0012\u0004\u0012\u00020g0\u0010\u0012\b\b\u0002\u0010i\u001a\u00020\u0014\u0012\b\b\u0002\u0010k\u001a\u00020j\u0012\b\b\u0002\u0010l\u001a\u00020\u0003\u0012\n\b\u0002\u0010n\u001a\u0004\u0018\u00010m\u0012\b\b\u0002\u0010o\u001a\u00020\u0014\u0012\b\b\u0002\u0010p\u001a\u00020\u0014\u0012\b\b\u0002\u0010q\u001a\u00020\u0014\u0012\b\b\u0002\u0010r\u001a\u00020\u0003\u0012\n\b\u0002\u0010t\u001a\u0004\u0018\u00010s\u0012\n\b\u0002\u0010v\u001a\u0004\u0018\u00010u\u0012\n\b\u0002\u0010x\u001a\u0004\u0018\u00010w\u0012\n\b\u0002\u0010z\u001a\u0004\u0018\u00010y\u0012\n\b\u0002\u0010{\u001a\u0004\u0018\u00010w\u0012\n\b\u0002\u0010}\u001a\u0004\u0018\u00010|\u0012\n\b\u0002\u0010\u007f\u001a\u0004\u0018\u00010~\u0012\f\b\u0002\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u0001\u0012\n\b\u0002\u0010\u0083\u0001\u001a\u00030\u0082\u0001\u0012\u0010\b\u0002\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010\u0010\u0012\f\b\u0002\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001\u0012\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u0014\u0012\u0010\b\u0002\u0010\u008a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010\u0010\u0012\f\b\u0002\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u0001\u0012\t\b\u0002\u0010\u008d\u0001\u001a\u00020\u0003\u0012\t\b\u0002\u0010\u008e\u0001\u001a\u00020\u0003\u0012\f\b\u0002\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u0001\u0012\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003\u0012\f\b\u0002\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u0001\u0012\f\b\u0002\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u0001\u0012\t\b\u0002\u0010\u0096\u0001\u001a\u00020\u0014\u0012\f\b\u0002\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u0001\u0012\t\b\u0002\u0010\u0099\u0001\u001a\u00020\u0014\u0012\f\b\u0002\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u0001\u0012\f\b\u0002\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u0001\u0012\n\b\u0002\u0010\u009f\u0001\u001a\u00030\u009e\u0001\u0012\f\b\u0002\u0010¡\u0001\u001a\u0005\u0018\u00010 \u0001\u0012\f\b\u0002\u0010£\u0001\u001a\u0005\u0018\u00010¢\u0001\u0012\f\b\u0002\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u0001\u0012\u0016\b\u0002\u0010§\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0012\u0005\u0012\u00030¦\u00010X\u0012\n\b\u0002\u0010©\u0001\u001a\u00030¨\u0001\u0012\f\b\u0002\u0010«\u0001\u001a\u0005\u0018\u00010ª\u0001\u0012\t\b\u0002\u0010¬\u0001\u001a\u00020\u0003\u0012\f\b\u0002\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u0001\u0012\f\b\u0002\u0010°\u0001\u001a\u0005\u0018\u00010¯\u0001\u0012\t\b\u0002\u0010±\u0001\u001a\u00020\u0003\u0012\t\b\u0002\u0010²\u0001\u001a\u00020\u0014\u0012\t\b\u0002\u0010³\u0001\u001a\u00020\u0014\u0012\t\b\u0002\u0010´\u0001\u001a\u00020\u0014\u0012\u000f\b\u0002\u0010µ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u0012\t\b\u0002\u0010¶\u0001\u001a\u00020\u0014\u0012\t\b\u0002\u0010·\u0001\u001a\u00020\u0014\u0012\f\b\u0002\u0010¹\u0001\u001a\u0005\u0018\u00010¸\u0001\u0012\f\b\u0002\u0010»\u0001\u001a\u0005\u0018\u00010º\u0001\u0012\f\b\u0002\u0010½\u0001\u001a\u0005\u0018\u00010¼\u0001\u0012\f\b\u0002\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u0001\u0012\t\b\u0002\u0010À\u0001\u001a\u00020\u0014\u0012\f\b\u0002\u0010Â\u0001\u001a\u0005\u0018\u00010Á\u0001\u0012\f\b\u0002\u0010Ä\u0001\u001a\u0005\u0018\u00010Ã\u0001\u0012\u0010\b\u0002\u0010Æ\u0001\u001a\t\u0012\u0005\u0012\u00030Å\u00010\u0010\u0012\t\b\u0002\u0010Ç\u0001\u001a\u00020\u0014\u0012\t\b\u0002\u0010È\u0001\u001a\u00020\u0014\u0012\f\b\u0002\u0010Ê\u0001\u001a\u0005\u0018\u00010É\u0001\u0012\t\b\u0002\u0010Ë\u0001\u001a\u00020\u0003\u0012\t\b\u0002\u0010Ì\u0001\u001a\u00020\u0003\u0012\t\b\u0002\u0010Í\u0001\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010Ï\u0001\u001a\t\u0012\u0005\u0012\u00030Î\u00010\u0010\u0012\f\b\u0002\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ð\u0001\u0012\t\b\u0002\u0010Ò\u0001\u001a\u00020\u0014\u0012\n\b\u0002\u0010Ô\u0001\u001a\u00030Ó\u0001¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001R\u001d\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0004\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001R\u001d\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0005\u0010×\u0001\u001a\u0006\bÚ\u0001\u0010Ù\u0001R\u001d\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0006\u0010×\u0001\u001a\u0006\bÛ\u0001\u0010Ù\u0001R\u001f\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\b\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001R\u001d\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\t\u0010×\u0001\u001a\u0006\bß\u0001\u0010Ù\u0001R\u001d\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\n\u0010×\u0001\u001a\u0006\bà\u0001\u0010Ù\u0001R\u001d\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u000b\u0010×\u0001\u001a\u0006\bá\u0001\u0010Ù\u0001R\u001d\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\f\u0010×\u0001\u001a\u0006\bâ\u0001\u0010Ù\u0001R\u001d\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\r\u0010×\u0001\u001a\u0006\bã\u0001\u0010Ù\u0001R\u001d\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u000e\u0010×\u0001\u001a\u0006\bä\u0001\u0010Ù\u0001R\u001d\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u000f\u0010×\u0001\u001a\u0006\bå\u0001\u0010Ù\u0001R\u001d\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0013\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001R\u001d\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0015\u0010é\u0001\u001a\u0006\bê\u0001\u0010ë\u0001R\u001d\u0010\u0016\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0016\u0010é\u0001\u001a\u0006\bì\u0001\u0010ë\u0001R\u001f\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0018\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001R\u001d\u0010\u001a\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001a\u0010ð\u0001\u001a\u0006\bñ\u0001\u0010ò\u0001R\u001d\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001b\u0010×\u0001\u001a\u0006\bó\u0001\u0010Ù\u0001R\u001d\u0010\u001c\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001c\u0010×\u0001\u001a\u0006\bô\u0001\u0010Ù\u0001R\u001d\u0010\u001d\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001d\u0010é\u0001\u001a\u0006\bõ\u0001\u0010ë\u0001R\u001d\u0010\u001e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001e\u0010×\u0001\u001a\u0006\bö\u0001\u0010Ù\u0001R\u001f\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b \u0010÷\u0001\u001a\u0006\bø\u0001\u0010ù\u0001R\u001f\u0010\"\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\"\u0010ú\u0001\u001a\u0006\bû\u0001\u0010ü\u0001R\u001f\u0010$\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b$\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u001f\u0010&\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b&\u0010\u0080\u0002\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002R\u001d\u0010'\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b'\u0010é\u0001\u001a\u0006\b\u0083\u0002\u0010ë\u0001R\u001d\u0010(\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b(\u0010é\u0001\u001a\u0006\b\u0084\u0002\u0010ë\u0001R\u001f\u0010*\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b*\u0010\u0085\u0002\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001d\u0010-\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b-\u0010×\u0001\u001a\u0006\b\u0088\u0002\u0010Ù\u0001R\u001d\u0010.\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b.\u0010é\u0001\u001a\u0006\b\u0089\u0002\u0010ë\u0001R\u001d\u0010/\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b/\u0010é\u0001\u001a\u0006\b\u008a\u0002\u0010ë\u0001R\u001d\u00100\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b0\u0010×\u0001\u001a\u0006\b\u008b\u0002\u0010Ù\u0001R\u001d\u00101\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b1\u0010×\u0001\u001a\u0006\b\u008c\u0002\u0010Ù\u0001R\u001f\u00105\u001a\u0004\u0018\u0001048\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b5\u0010\u008d\u0002\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002R\u001c\u00106\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b6\u0010é\u0001\u001a\u0005\b6\u0010ë\u0001R\u001f\u00108\u001a\u0004\u0018\u0001078\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b8\u0010\u0090\u0002\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002R\u001c\u00109\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b9\u0010é\u0001\u001a\u0005\b9\u0010ë\u0001R\u001c\u0010:\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b:\u0010é\u0001\u001a\u0005\b:\u0010ë\u0001R\u001f\u0010<\u001a\u0004\u0018\u00010;8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b<\u0010\u0093\u0002\u001a\u0006\b\u0094\u0002\u0010\u0095\u0002R\u001d\u0010=\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b=\u0010×\u0001\u001a\u0006\b\u0096\u0002\u0010Ù\u0001R\u001d\u0010>\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b>\u0010×\u0001\u001a\u0006\b\u0097\u0002\u0010Ù\u0001R\u001c\u0010?\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b?\u0010é\u0001\u001a\u0005\b?\u0010ë\u0001R\u001d\u0010B\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bB\u0010×\u0001\u001a\u0006\b\u0098\u0002\u0010Ù\u0001R\u001d\u0010D\u001a\u00020C8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bD\u0010\u0099\u0002\u001a\u0006\b\u009a\u0002\u0010\u009b\u0002R\u001f\u0010E\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bE\u0010ý\u0001\u001a\u0006\b\u009c\u0002\u0010ÿ\u0001R\u001d\u0010F\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bF\u0010é\u0001\u001a\u0006\b\u009d\u0002\u0010ë\u0001R\u001d\u0010G\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bG\u0010×\u0001\u001a\u0006\b\u009e\u0002\u0010Ù\u0001R%\u0010H\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0017\n\u0005\bH\u0010×\u0001\u0012\u0006\b \u0002\u0010¡\u0002\u001a\u0006\b\u009f\u0002\u0010Ù\u0001R\u001d\u0010I\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bI\u0010×\u0001\u001a\u0006\b¢\u0002\u0010Ù\u0001R%\u0010J\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0017\n\u0005\bJ\u0010×\u0001\u0012\u0006\b¤\u0002\u0010¡\u0002\u001a\u0006\b£\u0002\u0010Ù\u0001R\u001c\u0010M\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bM\u0010é\u0001\u001a\u0005\bM\u0010ë\u0001R\u001f\u0010O\u001a\u0004\u0018\u00010N8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bO\u0010¥\u0002\u001a\u0006\b¦\u0002\u0010§\u0002R\u001f\u0010\\\u001a\u0004\u0018\u00010[8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\\\u0010¨\u0002\u001a\u0006\b©\u0002\u0010ª\u0002R\u001d\u0010]\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b]\u0010×\u0001\u001a\u0006\b«\u0002\u0010Ù\u0001R\u001f\u0010_\u001a\u0004\u0018\u00010^8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b_\u0010¬\u0002\u001a\u0006\b\u00ad\u0002\u0010®\u0002R\u001f\u0010a\u001a\u0004\u0018\u00010`8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\ba\u0010¯\u0002\u001a\u0006\b°\u0002\u0010±\u0002R\u001f\u0010c\u001a\u0004\u0018\u00010b8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bc\u0010²\u0002\u001a\u0006\b³\u0002\u0010´\u0002R\u001d\u0010e\u001a\u00020d8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\be\u0010µ\u0002\u001a\u0006\b¶\u0002\u0010·\u0002R\u001d\u0010f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bf\u0010×\u0001\u001a\u0006\b¸\u0002\u0010Ù\u0001R\u001d\u0010i\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bi\u0010é\u0001\u001a\u0006\b¹\u0002\u0010ë\u0001R\u001d\u0010k\u001a\u00020j8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bk\u0010º\u0002\u001a\u0006\b»\u0002\u0010¼\u0002R\u001d\u0010l\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bl\u0010×\u0001\u001a\u0006\b½\u0002\u0010Ù\u0001R\u001f\u0010n\u001a\u0004\u0018\u00010m8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bn\u0010¾\u0002\u001a\u0006\b¿\u0002\u0010À\u0002R\u001d\u0010o\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bo\u0010é\u0001\u001a\u0006\bÁ\u0002\u0010ë\u0001R\u001d\u0010p\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bp\u0010é\u0001\u001a\u0006\bÂ\u0002\u0010ë\u0001R\u001c\u0010q\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bq\u0010é\u0001\u001a\u0005\bq\u0010ë\u0001R\u001d\u0010r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\br\u0010×\u0001\u001a\u0006\bÃ\u0002\u0010Ù\u0001R\u001f\u0010t\u001a\u0004\u0018\u00010s8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bt\u0010Ä\u0002\u001a\u0006\bÅ\u0002\u0010Æ\u0002R\u001f\u0010v\u001a\u0004\u0018\u00010u8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bv\u0010Ç\u0002\u001a\u0006\bÈ\u0002\u0010É\u0002R\u001f\u0010x\u001a\u0004\u0018\u00010w8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bx\u0010Ê\u0002\u001a\u0006\bË\u0002\u0010Ì\u0002R\u001f\u0010z\u001a\u0004\u0018\u00010y8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bz\u0010Í\u0002\u001a\u0006\bÎ\u0002\u0010Ï\u0002R\u001f\u0010{\u001a\u0004\u0018\u00010w8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b{\u0010Ê\u0002\u001a\u0006\bÐ\u0002\u0010Ì\u0002R\u001f\u0010}\u001a\u0004\u0018\u00010|8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b}\u0010Ñ\u0002\u001a\u0006\bÒ\u0002\u0010Ó\u0002R\u001f\u0010\u007f\u001a\u0004\u0018\u00010~8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u007f\u0010Ô\u0002\u001a\u0006\bÕ\u0002\u0010Ö\u0002R\"\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010×\u0002\u001a\u0006\bØ\u0002\u0010Ù\u0002R \u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010Ú\u0002\u001a\u0006\bÛ\u0002\u0010Ü\u0002R\"\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010Ý\u0002\u001a\u0006\bÞ\u0002\u0010ß\u0002R\u001f\u0010\u0088\u0001\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010é\u0001\u001a\u0006\b\u0088\u0001\u0010ë\u0001R\"\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010à\u0002\u001a\u0006\bá\u0002\u0010â\u0002R\u001f\u0010\u008d\u0001\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010×\u0001\u001a\u0006\bã\u0002\u0010Ù\u0001R\u001f\u0010\u008e\u0001\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010×\u0001\u001a\u0006\bä\u0002\u0010Ù\u0001R\"\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010å\u0002\u001a\u0006\bæ\u0002\u0010ç\u0002R\u001f\u0010\u0091\u0001\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010×\u0001\u001a\u0006\bè\u0002\u0010Ù\u0001R\"\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010é\u0002\u001a\u0006\bê\u0002\u0010ë\u0002R\"\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010ì\u0002\u001a\u0006\bí\u0002\u0010î\u0002R\u001f\u0010\u0096\u0001\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010é\u0001\u001a\u0006\bï\u0002\u0010ë\u0001R\"\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010ð\u0002\u001a\u0006\bñ\u0002\u0010ò\u0002R\u001f\u0010\u0099\u0001\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010é\u0001\u001a\u0006\bó\u0002\u0010ë\u0001R\"\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010ô\u0002\u001a\u0006\bõ\u0002\u0010ö\u0002R\"\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010÷\u0002\u001a\u0006\bø\u0002\u0010ù\u0002R \u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010ú\u0002\u001a\u0006\bû\u0002\u0010ü\u0002R\"\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b¡\u0001\u0010ý\u0002\u001a\u0006\bþ\u0002\u0010ÿ\u0002R*\u0010£\u0001\u001a\u0005\u0018\u00010¢\u00018\u0006X\u0087\u0004¢\u0006\u0018\n\u0006\b£\u0001\u0010\u0080\u0003\u0012\u0006\b\u0083\u0003\u0010¡\u0002\u001a\u0006\b\u0081\u0003\u0010\u0082\u0003R\"\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b¥\u0001\u0010\u0084\u0003\u001a\u0006\b\u0085\u0003\u0010\u0086\u0003R \u0010©\u0001\u001a\u00030¨\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b©\u0001\u0010\u0087\u0003\u001a\u0006\b\u0088\u0003\u0010\u0089\u0003R\"\u0010«\u0001\u001a\u0005\u0018\u00010ª\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b«\u0001\u0010\u008a\u0003\u001a\u0006\b\u008b\u0003\u0010\u008c\u0003R\u001f\u0010¬\u0001\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b¬\u0001\u0010×\u0001\u001a\u0006\b\u008d\u0003\u0010Ù\u0001R\"\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b®\u0001\u0010\u008e\u0003\u001a\u0006\b\u008f\u0003\u0010\u0090\u0003R\"\u0010°\u0001\u001a\u0005\u0018\u00010¯\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b°\u0001\u0010\u0091\u0003\u001a\u0006\b\u0092\u0003\u0010\u0093\u0003R\u001f\u0010±\u0001\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b±\u0001\u0010×\u0001\u001a\u0006\b\u0094\u0003\u0010Ù\u0001R\u001f\u0010²\u0001\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b²\u0001\u0010é\u0001\u001a\u0006\b\u0095\u0003\u0010ë\u0001R\u001f\u0010³\u0001\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b³\u0001\u0010é\u0001\u001a\u0006\b\u0096\u0003\u0010ë\u0001R\u001f\u0010´\u0001\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b´\u0001\u0010é\u0001\u001a\u0006\b\u0097\u0003\u0010ë\u0001R\u001f\u0010¶\u0001\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b¶\u0001\u0010é\u0001\u001a\u0006\b\u0098\u0003\u0010ë\u0001R\u001f\u0010·\u0001\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b·\u0001\u0010é\u0001\u001a\u0006\b\u0099\u0003\u0010ë\u0001R\"\u0010¹\u0001\u001a\u0005\u0018\u00010¸\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b¹\u0001\u0010\u009a\u0003\u001a\u0006\b\u009b\u0003\u0010\u009c\u0003R\"\u0010»\u0001\u001a\u0005\u0018\u00010º\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b»\u0001\u0010\u009d\u0003\u001a\u0006\b\u009e\u0003\u0010\u009f\u0003R\"\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b½\u0001\u0010 \u0003\u001a\u0006\b¡\u0003\u0010¢\u0003R\"\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b¿\u0001\u0010£\u0003\u001a\u0006\b¤\u0003\u0010¥\u0003R\u001f\u0010À\u0001\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bÀ\u0001\u0010é\u0001\u001a\u0006\b¦\u0003\u0010ë\u0001R\"\u0010Â\u0001\u001a\u0005\u0018\u00010Á\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bÂ\u0001\u0010§\u0003\u001a\u0006\b¨\u0003\u0010©\u0003R\"\u0010Ä\u0001\u001a\u0005\u0018\u00010Ã\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bÄ\u0001\u0010ª\u0003\u001a\u0006\b«\u0003\u0010¬\u0003R\u001f\u0010Ç\u0001\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bÇ\u0001\u0010é\u0001\u001a\u0006\b\u00ad\u0003\u0010ë\u0001R\u001f\u0010È\u0001\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bÈ\u0001\u0010é\u0001\u001a\u0006\b®\u0003\u0010ë\u0001R\"\u0010Ê\u0001\u001a\u0005\u0018\u00010É\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bÊ\u0001\u0010¯\u0003\u001a\u0006\b°\u0003\u0010±\u0003R\u001f\u0010Ë\u0001\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bË\u0001\u0010×\u0001\u001a\u0006\b²\u0003\u0010Ù\u0001R\u001f\u0010Ì\u0001\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bÌ\u0001\u0010×\u0001\u001a\u0006\b³\u0003\u0010Ù\u0001R\u001f\u0010Í\u0001\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bÍ\u0001\u0010×\u0001\u001a\u0006\b´\u0003\u0010Ù\u0001R\"\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ð\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bÑ\u0001\u0010µ\u0003\u001a\u0006\b¶\u0003\u0010·\u0003R\u001f\u0010Ò\u0001\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bÒ\u0001\u0010é\u0001\u001a\u0006\b¸\u0003\u0010ë\u0001R#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0011\u0010¹\u0003\u001a\u0006\bº\u0003\u0010»\u0003R#\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b,\u0010¹\u0003\u001a\u0006\b¼\u0003\u0010»\u0003R#\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b3\u0010¹\u0003\u001a\u0006\b½\u0003\u0010»\u0003R#\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bA\u0010¹\u0003\u001a\u0006\b¾\u0003\u0010»\u0003R#\u0010L\u001a\b\u0012\u0004\u0012\u00020K0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bL\u0010¹\u0003\u001a\u0006\b¿\u0003\u0010»\u0003R+\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0\u00108\u0006X\u0087\u0004¢\u0006\u0017\n\u0005\bQ\u0010¹\u0003\u0012\u0006\bÁ\u0003\u0010¡\u0002\u001a\u0006\bÀ\u0003\u0010»\u0003R#\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bS\u0010¹\u0003\u001a\u0006\bÂ\u0003\u0010»\u0003R#\u0010U\u001a\b\u0012\u0004\u0012\u00020T0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bU\u0010¹\u0003\u001a\u0006\bÃ\u0003\u0010»\u0003R#\u0010W\u001a\b\u0012\u0004\u0012\u00020V0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bW\u0010¹\u0003\u001a\u0006\bÄ\u0003\u0010»\u0003R)\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020Y0X8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bZ\u0010Å\u0003\u001a\u0006\bÆ\u0003\u0010Ç\u0003R#\u0010h\u001a\b\u0012\u0004\u0012\u00020g0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bh\u0010¹\u0003\u001a\u0006\bÈ\u0003\u0010»\u0003R&\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010¹\u0003\u001a\u0006\bÉ\u0003\u0010»\u0003R&\u0010\u008a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010¹\u0003\u001a\u0006\bÊ\u0003\u0010»\u0003R,\u0010§\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0012\u0005\u0012\u00030¦\u00010X8\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b§\u0001\u0010Å\u0003\u001a\u0006\bË\u0003\u0010Ç\u0003R%\u0010µ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bµ\u0001\u0010¹\u0003\u001a\u0006\bÌ\u0003\u0010»\u0003R&\u0010Æ\u0001\u001a\t\u0012\u0005\u0012\u00030Å\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bÆ\u0001\u0010¹\u0003\u001a\u0006\bÍ\u0003\u0010»\u0003R&\u0010Ï\u0001\u001a\t\u0012\u0005\u0012\u00030Î\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bÏ\u0001\u0010¹\u0003\u001a\u0006\bÎ\u0003\u0010»\u0003¨\u0006Ð\u0003"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "name", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, "Lcom/swiggy/presentation/food/v2/RestaurantSlugs;", "slugs", "unique_id", "cloudinary_image_id", "address", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY, "area_name", "cost_for_two", "cost_for_two_message", "", "cuisines", "", "avg_rating", "", "veg", "favourite", "Lcom/swiggy/presentation/food/v2/FeeDetails;", "fee_details", "", "parent_id", "avg_rating_string", "total_ratings_string", "promoted", "ad_tracking_id", "Lcom/swiggy/presentation/food/v2/RestaurantSla;", "sla", "Lcom/swiggy/presentation/food/v2/RestaurantAvailability;", "availability", "Lcom/swiggy/presentation/food/v2/AggregatedDiscountInfo;", "aggregated_discount_info", "Lcom/swiggy/presentation/food/v2/RestaurantBadges;", "badges", "select", "sld", "Lcom/swiggy/presentation/food/v2/ToolTip;", "tool_tip", "Lcom/swiggy/gandalf/widgets/v2/Ribbon;", "ribbon", "slug_string", "multi_outlet", "third_party_address", "third_party_vendor", "new_user_default_string", "Lcom/swiggy/presentation/food/v2/RatingDisposition;", "rating_disposition_list", "Lcom/swiggy/presentation/food/v2/UserLastRatingDetails;", "user_last_rating_details", "is_preorderable", "Lcom/swiggy/presentation/food/v2/PreOrderSlot;", "pre_order_slot", "is_festive_preorder", "is_cafe", "Lcom/swiggy/presentation/food/v2/RestaurantTakeawayInfo;", "takeaway_info", "unorderable_message", "full_address", "is_open", "Lcom/swiggy/presentation/food/v2/RestaurantLabel;", "labels", "logo", "", "total_ratings", "aggregated_discount_info_v2", "has_surge", "type", "favorite", "similar_restaurant_available", "trade_campaign_headers", "Lcom/swiggy/presentation/food/v2/NudgeBanner;", "nudge_banners", "is_slot_invalid", "Lcom/swiggy/presentation/food/v2/HeaderBanner;", "header_banner", "Lcom/swiggy/presentation/food/v2/GeneralPurposeInfo;", "general_purpose_info_list", "Lcom/swiggy/presentation/food/v2/ExpectationNotifier;", "expectation_notifiers", "Lcom/swiggy/presentation/food/v2/TradeCampaignHeader;", "trade_campaign_headers_v2", "Lcom/swiggy/presentation/food/v2/GeneralPurposeOuterInfo;", "general_purpose_info_list_v2", "", "Lcom/swiggy/presentation/food/v2/ItemNudge;", "item_nudges", "Lcom/swiggy/sand/badges/v1/BadgesEntityResponse;", "badges_v2", "alt_text", "Lcom/swiggy/presentation/food/v2/RestaurantInfo$Accessibility;", "accessibility", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/AggregatedDiscountInfoV3;", "aggregated_discount_info_v3", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LoyaltyDiscoverPresentationInfo;", "loyalty_discover_presentation_info", "Lcom/swiggy/presentation/food/v2/RatingSlab;", "rating_slab", "availability_serviceability_message", "Lcom/swiggy/presentation/food/v2/RestAttributes;", Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, "has_healthy_items", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "restaurant_category", "background_image", "Lcom/swiggy/presentation/food/v2/OrderabilityCommunication;", "orderability_communication", "has_bestseller_items", "has_guiltfree_items", "is_guiltfree_brand", "brand_header_text", "Lcom/swiggy/presentation/food/v2/BrandPages;", "brand_pages", "Lcom/swiggy/presentation/food/v2/NearestOutletNudge;", "nearest_outlet_nudge", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/presentation/food/v2/DisabledInfo;", "disabled_info", "read_reviews_cta", "Lcom/swiggy/presentation/food/v2/AdsUI;", "differentiated_ui", "Lcom/swiggy/presentation/food/v2/ReviewsSummary;", "reviews_summary", "Lcom/swiggy/storefront/checkout/foodbl/v1/DiscoverCartOrderabilityResponse;", "cart_orderability_nudge_banner", "Lcom/swiggy/presentation/food/v2/RestaurantDisplayType;", "display_type", "Lcom/swiggy/presentation/food/v2/MediaDetails;", "media_details", "Lcom/swiggy/presentation/food/v2/ShowAllOutlet;", "show_all_outlet", "is_newly_onboarded", "Lcom/swiggy/presentation/food/v2/CreatorContent;", "creator_contents", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/AggregatedDiscountInfoV4;", "aggregated_discount_info_v4", "area_postal_code", "lat_long", "Lcom/swiggy/presentation/food/v2/RxPersonalizedMarker;", "rx_personalized_marker", "restaurant_description", "Lcom/swiggy/gandalf/widgets/v2/HelpCard;", "help_card", "Lcom/swiggy/presentation/food/v2/CategoryOrderValueConstraints;", "constraints", "enable_menuv2_bulk_edit_quantity", "Lcom/swiggy/presentation/food/v2/RestaurantOfferPresentationInfo;", "restaurant_offer_presentation_info", "has_kidscategory_items", "Lcom/swiggy/presentation/food/v2/TrainOrderDetails;", "train_order_details", "Lcom/swiggy/presentation/food/v2/ExternalRatings;", "external_ratings", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;", "ratings_display_preference", "Lcom/swiggy/presentation/food/v2/BackgroundImageOverlayInfo;", "background_image_overlay_info", "Lcom/swiggy/presentation/food/v2/PocketHeroMenuHeaderDropDown;", "pocket_hero_menu_dropdown", "Lcom/swiggy/presentation/food/v2/PocketHeroToolTip;", "pocket_hero_tool_tip", "Lcom/swiggy/presentation/food/v2/OfferCommsStyle;", "offer_comms_style", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;", "menu_page_display_type", "Lcom/swiggy/presentation/food/v2/PocketHeroMenuHeaderPopUp;", "pocket_hero_menu_popup", "pocket_hero_cart_type", "Lcom/swiggy/presentation/food/v2/MenuHeaderLottie;", "menu_header_lottie", "Lcom/swiggy/presentation/food/v2/FeaturedSectionInfo;", "featured_section_info", FirebaseAnalytics.Param.CAMPAIGN_ID, "disable_search", "hide_group_order", "hide_additional_options", "request_contexts", "has_bolt_items", "has_static_info", "Lcom/swiggy/presentation/food/v2/StaticRestaurantInfo;", "static_info", "Lcom/swiggy/presentation/food/v2/DishStyle;", "dish_style", "Lcom/swiggy/presentation/food/v2/MenuScrollConfig;", "menu_scroll_config", "Lcom/swiggy/presentation/food/v2/RatingsPresentationConfig;", "ratings_presentation_config", "show_eo_offer", "Lcom/swiggy/presentation/food/v2/RestaurantFooterInfo;", "restaurant_footer_info", "Lcom/swiggy/presentation/food/v2/PriceComparisonComms;", "price_comparison_comms", "Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList;", "widget_badges", "enable_widget_badges", "hide_ratings", "Lcom/swiggy/presentation/food/v2/TimingsInfo;", "timings_info", EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER, "postal_code", "state", "Lcom/swiggy/presentation/food/v2/PreNudgeBanner;", "pre_nudge_banners", "Lcom/swiggy/presentation/food/v2/DynamicSla;", "dynamic_sla", "hide_cuisines", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/RestaurantSlugs;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;FZZLcom/swiggy/presentation/food/v2/FeeDetails;JLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/swiggy/presentation/food/v2/RestaurantSla;Lcom/swiggy/presentation/food/v2/RestaurantAvailability;Lcom/swiggy/presentation/food/v2/AggregatedDiscountInfo;Lcom/swiggy/presentation/food/v2/RestaurantBadges;ZZLcom/swiggy/presentation/food/v2/ToolTip;Ljava/util/List;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/presentation/food/v2/UserLastRatingDetails;ZLcom/swiggy/presentation/food/v2/PreOrderSlot;ZZLcom/swiggy/presentation/food/v2/RestaurantTakeawayInfo;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;ILcom/swiggy/presentation/food/v2/AggregatedDiscountInfo;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLcom/swiggy/presentation/food/v2/HeaderBanner;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/swiggy/sand/badges/v1/BadgesEntityResponse;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/RestaurantInfo$Accessibility;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/AggregatedDiscountInfoV3;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LoyaltyDiscoverPresentationInfo;Lcom/swiggy/presentation/food/v2/RatingSlab;Ljava/lang/String;Ljava/util/List;ZLcom/swiggy/ordercategoryservice/v1/RestaurantCategory;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/OrderabilityCommunication;ZZZLjava/lang/String;Lcom/swiggy/presentation/food/v2/BrandPages;Lcom/swiggy/presentation/food/v2/NearestOutletNudge;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/presentation/food/v2/DisabledInfo;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/presentation/food/v2/AdsUI;Lcom/swiggy/presentation/food/v2/ReviewsSummary;Lcom/swiggy/storefront/checkout/foodbl/v1/DiscoverCartOrderabilityResponse;Lcom/swiggy/presentation/food/v2/RestaurantDisplayType;Ljava/util/List;Lcom/swiggy/presentation/food/v2/ShowAllOutlet;ZLjava/util/List;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/AggregatedDiscountInfoV4;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/RxPersonalizedMarker;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/HelpCard;Lcom/swiggy/presentation/food/v2/CategoryOrderValueConstraints;ZLcom/swiggy/presentation/food/v2/RestaurantOfferPresentationInfo;ZLcom/swiggy/presentation/food/v2/TrainOrderDetails;Lcom/swiggy/presentation/food/v2/ExternalRatings;Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;Lcom/swiggy/presentation/food/v2/BackgroundImageOverlayInfo;Lcom/swiggy/presentation/food/v2/PocketHeroMenuHeaderDropDown;Lcom/swiggy/presentation/food/v2/PocketHeroToolTip;Ljava/util/Map;Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;Lcom/swiggy/presentation/food/v2/PocketHeroMenuHeaderPopUp;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/MenuHeaderLottie;Lcom/swiggy/presentation/food/v2/FeaturedSectionInfo;Ljava/lang/String;ZZZLjava/util/List;ZZLcom/swiggy/presentation/food/v2/StaticRestaurantInfo;Lcom/swiggy/presentation/food/v2/DishStyle;Lcom/swiggy/presentation/food/v2/MenuScrollConfig;Lcom/swiggy/presentation/food/v2/RatingsPresentationConfig;ZLcom/swiggy/presentation/food/v2/RestaurantFooterInfo;Lcom/swiggy/presentation/food/v2/PriceComparisonComms;Ljava/util/List;ZZLcom/swiggy/presentation/food/v2/TimingsInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/presentation/food/v2/DynamicSla;ZLokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getName", "getCity", "Lcom/swiggy/presentation/food/v2/RestaurantSlugs;", "getSlugs", "()Lcom/swiggy/presentation/food/v2/RestaurantSlugs;", "getUnique_id", "getCloudinary_image_id", "getAddress", "getLocality", "getArea_name", "getCost_for_two", "getCost_for_two_message", "F", "getAvg_rating", "()F", "Z", "getVeg", "()Z", "getFavourite", "Lcom/swiggy/presentation/food/v2/FeeDetails;", "getFee_details", "()Lcom/swiggy/presentation/food/v2/FeeDetails;", "J", "getParent_id", "()J", "getAvg_rating_string", "getTotal_ratings_string", "getPromoted", "getAd_tracking_id", "Lcom/swiggy/presentation/food/v2/RestaurantSla;", "getSla", "()Lcom/swiggy/presentation/food/v2/RestaurantSla;", "Lcom/swiggy/presentation/food/v2/RestaurantAvailability;", "getAvailability", "()Lcom/swiggy/presentation/food/v2/RestaurantAvailability;", "Lcom/swiggy/presentation/food/v2/AggregatedDiscountInfo;", "getAggregated_discount_info", "()Lcom/swiggy/presentation/food/v2/AggregatedDiscountInfo;", "Lcom/swiggy/presentation/food/v2/RestaurantBadges;", "getBadges", "()Lcom/swiggy/presentation/food/v2/RestaurantBadges;", "getSelect", "getSld", "Lcom/swiggy/presentation/food/v2/ToolTip;", "getTool_tip", "()Lcom/swiggy/presentation/food/v2/ToolTip;", "getSlug_string", "getMulti_outlet", "getThird_party_address", "getThird_party_vendor", "getNew_user_default_string", "Lcom/swiggy/presentation/food/v2/UserLastRatingDetails;", "getUser_last_rating_details", "()Lcom/swiggy/presentation/food/v2/UserLastRatingDetails;", "Lcom/swiggy/presentation/food/v2/PreOrderSlot;", "getPre_order_slot", "()Lcom/swiggy/presentation/food/v2/PreOrderSlot;", "Lcom/swiggy/presentation/food/v2/RestaurantTakeawayInfo;", "getTakeaway_info", "()Lcom/swiggy/presentation/food/v2/RestaurantTakeawayInfo;", "getUnorderable_message", "getFull_address", "getLogo", "I", "getTotal_ratings", "()I", "getAggregated_discount_info_v2", "getHas_surge", "getType", "getFavorite", "getFavorite$annotations", "()V", "getSimilar_restaurant_available", "getTrade_campaign_headers", "getTrade_campaign_headers$annotations", "Lcom/swiggy/presentation/food/v2/HeaderBanner;", "getHeader_banner", "()Lcom/swiggy/presentation/food/v2/HeaderBanner;", "Lcom/swiggy/sand/badges/v1/BadgesEntityResponse;", "getBadges_v2", "()Lcom/swiggy/sand/badges/v1/BadgesEntityResponse;", "getAlt_text", "Lcom/swiggy/presentation/food/v2/RestaurantInfo$Accessibility;", "getAccessibility", "()Lcom/swiggy/presentation/food/v2/RestaurantInfo$Accessibility;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/AggregatedDiscountInfoV3;", "getAggregated_discount_info_v3", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/AggregatedDiscountInfoV3;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LoyaltyDiscoverPresentationInfo;", "getLoyalty_discover_presentation_info", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LoyaltyDiscoverPresentationInfo;", "Lcom/swiggy/presentation/food/v2/RatingSlab;", "getRating_slab", "()Lcom/swiggy/presentation/food/v2/RatingSlab;", "getAvailability_serviceability_message", "getHas_healthy_items", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "getRestaurant_category", "()Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "getBackground_image", "Lcom/swiggy/presentation/food/v2/OrderabilityCommunication;", "getOrderability_communication", "()Lcom/swiggy/presentation/food/v2/OrderabilityCommunication;", "getHas_bestseller_items", "getHas_guiltfree_items", "getBrand_header_text", "Lcom/swiggy/presentation/food/v2/BrandPages;", "getBrand_pages", "()Lcom/swiggy/presentation/food/v2/BrandPages;", "Lcom/swiggy/presentation/food/v2/NearestOutletNudge;", "getNearest_outlet_nudge", "()Lcom/swiggy/presentation/food/v2/NearestOutletNudge;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/presentation/food/v2/DisabledInfo;", "getDisabled_info", "()Lcom/swiggy/presentation/food/v2/DisabledInfo;", "getRead_reviews_cta", "Lcom/swiggy/presentation/food/v2/AdsUI;", "getDifferentiated_ui", "()Lcom/swiggy/presentation/food/v2/AdsUI;", "Lcom/swiggy/presentation/food/v2/ReviewsSummary;", "getReviews_summary", "()Lcom/swiggy/presentation/food/v2/ReviewsSummary;", "Lcom/swiggy/storefront/checkout/foodbl/v1/DiscoverCartOrderabilityResponse;", "getCart_orderability_nudge_banner", "()Lcom/swiggy/storefront/checkout/foodbl/v1/DiscoverCartOrderabilityResponse;", "Lcom/swiggy/presentation/food/v2/RestaurantDisplayType;", "getDisplay_type", "()Lcom/swiggy/presentation/food/v2/RestaurantDisplayType;", "Lcom/swiggy/presentation/food/v2/ShowAllOutlet;", "getShow_all_outlet", "()Lcom/swiggy/presentation/food/v2/ShowAllOutlet;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/AggregatedDiscountInfoV4;", "getAggregated_discount_info_v4", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/AggregatedDiscountInfoV4;", "getArea_postal_code", "getLat_long", "Lcom/swiggy/presentation/food/v2/RxPersonalizedMarker;", "getRx_personalized_marker", "()Lcom/swiggy/presentation/food/v2/RxPersonalizedMarker;", "getRestaurant_description", "Lcom/swiggy/gandalf/widgets/v2/HelpCard;", "getHelp_card", "()Lcom/swiggy/gandalf/widgets/v2/HelpCard;", "Lcom/swiggy/presentation/food/v2/CategoryOrderValueConstraints;", "getConstraints", "()Lcom/swiggy/presentation/food/v2/CategoryOrderValueConstraints;", "getEnable_menuv2_bulk_edit_quantity", "Lcom/swiggy/presentation/food/v2/RestaurantOfferPresentationInfo;", "getRestaurant_offer_presentation_info", "()Lcom/swiggy/presentation/food/v2/RestaurantOfferPresentationInfo;", "getHas_kidscategory_items", "Lcom/swiggy/presentation/food/v2/TrainOrderDetails;", "getTrain_order_details", "()Lcom/swiggy/presentation/food/v2/TrainOrderDetails;", "Lcom/swiggy/presentation/food/v2/ExternalRatings;", "getExternal_ratings", "()Lcom/swiggy/presentation/food/v2/ExternalRatings;", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;", "getRatings_display_preference", "()Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;", "Lcom/swiggy/presentation/food/v2/BackgroundImageOverlayInfo;", "getBackground_image_overlay_info", "()Lcom/swiggy/presentation/food/v2/BackgroundImageOverlayInfo;", "Lcom/swiggy/presentation/food/v2/PocketHeroMenuHeaderDropDown;", "getPocket_hero_menu_dropdown", "()Lcom/swiggy/presentation/food/v2/PocketHeroMenuHeaderDropDown;", "getPocket_hero_menu_dropdown$annotations", "Lcom/swiggy/presentation/food/v2/PocketHeroToolTip;", "getPocket_hero_tool_tip", "()Lcom/swiggy/presentation/food/v2/PocketHeroToolTip;", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;", "getMenu_page_display_type", "()Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;", "Lcom/swiggy/presentation/food/v2/PocketHeroMenuHeaderPopUp;", "getPocket_hero_menu_popup", "()Lcom/swiggy/presentation/food/v2/PocketHeroMenuHeaderPopUp;", "getPocket_hero_cart_type", "Lcom/swiggy/presentation/food/v2/MenuHeaderLottie;", "getMenu_header_lottie", "()Lcom/swiggy/presentation/food/v2/MenuHeaderLottie;", "Lcom/swiggy/presentation/food/v2/FeaturedSectionInfo;", "getFeatured_section_info", "()Lcom/swiggy/presentation/food/v2/FeaturedSectionInfo;", "getCampaign_id", "getDisable_search", "getHide_group_order", "getHide_additional_options", "getHas_bolt_items", "getHas_static_info", "Lcom/swiggy/presentation/food/v2/StaticRestaurantInfo;", "getStatic_info", "()Lcom/swiggy/presentation/food/v2/StaticRestaurantInfo;", "Lcom/swiggy/presentation/food/v2/DishStyle;", "getDish_style", "()Lcom/swiggy/presentation/food/v2/DishStyle;", "Lcom/swiggy/presentation/food/v2/MenuScrollConfig;", "getMenu_scroll_config", "()Lcom/swiggy/presentation/food/v2/MenuScrollConfig;", "Lcom/swiggy/presentation/food/v2/RatingsPresentationConfig;", "getRatings_presentation_config", "()Lcom/swiggy/presentation/food/v2/RatingsPresentationConfig;", "getShow_eo_offer", "Lcom/swiggy/presentation/food/v2/RestaurantFooterInfo;", "getRestaurant_footer_info", "()Lcom/swiggy/presentation/food/v2/RestaurantFooterInfo;", "Lcom/swiggy/presentation/food/v2/PriceComparisonComms;", "getPrice_comparison_comms", "()Lcom/swiggy/presentation/food/v2/PriceComparisonComms;", "getEnable_widget_badges", "getHide_ratings", "Lcom/swiggy/presentation/food/v2/TimingsInfo;", "getTimings_info", "()Lcom/swiggy/presentation/food/v2/TimingsInfo;", "getPhone", "getPostal_code", "getState", "Lcom/swiggy/presentation/food/v2/DynamicSla;", "getDynamic_sla", "()Lcom/swiggy/presentation/food/v2/DynamicSla;", "getHide_cuisines", "Ljava/util/List;", "getCuisines", "()Ljava/util/List;", "getRibbon", "getRating_disposition_list", "getLabels", "getNudge_banners", "getGeneral_purpose_info_list", "getGeneral_purpose_info_list$annotations", "getExpectation_notifiers", "getTrade_campaign_headers_v2", "getGeneral_purpose_info_list_v2", "Ljava/util/Map;", "getItem_nudges", "()Ljava/util/Map;", "getAttributes", "getMedia_details", "getCreator_contents", "getOffer_comms_style", "getRequest_contexts", "getWidget_badges", "getPre_nudge_banners", "Accessibility", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantInfo extends Message {

    @NotNull
    public static final ProtoAdapter<RestaurantInfo> ADAPTER = new ga(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RestaurantInfo.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantInfo$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = SkeinParameters.PARAM_TYPE_OUTPUT, tag = 64)
    private final Accessibility accessibility;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "adTrackingId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    @NotNull
    private final String ad_tracking_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String address;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AggregatedDiscountInfo#ADAPTER", jsonName = "aggregatedDiscountInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
    private final AggregatedDiscountInfo aggregated_discount_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AggregatedDiscountInfo#ADAPTER", jsonName = "aggregatedDiscountInfoV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 47, tag = SkeinParameters.PARAM_TYPE_MESSAGE)
    private final AggregatedDiscountInfo aggregated_discount_info_v2;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.AggregatedDiscountInfoV3#ADAPTER", jsonName = "aggregatedDiscountInfoV3", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 64, tag = 65)
    private final AggregatedDiscountInfoV3 aggregated_discount_info_v3;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.AggregatedDiscountInfoV4#ADAPTER", jsonName = "aggregatedDiscountInfoV4", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 90, tag = 91)
    private final AggregatedDiscountInfoV4 aggregated_discount_info_v4;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 62, tag = SkeinParameters.PARAM_TYPE_OUTPUT)
    @NotNull
    private final String alt_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "areaName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String area_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "areaPostalCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 91, tag = 92)
    @NotNull
    private final String area_postal_code;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestAttributes#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 68, tag = 69)
    @NotNull
    private final List<RestAttributes> attributes;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantAvailability#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    private final RestaurantAvailability availability;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "availabilityServiceabilityMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 67, tag = 68)
    @NotNull
    private final String availability_serviceability_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "avgRating", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final float avg_rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "avgRatingString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final String avg_rating_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 71, tag = 72)
    @NotNull
    private final String background_image;

    @WireField(adapter = "com.swiggy.presentation.food.v2.BackgroundImageOverlayInfo#ADAPTER", jsonName = "backgroundImageOverlayInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, tag = PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE)
    private final BackgroundImageOverlayInfo background_image_overlay_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantBadges#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
    private final RestaurantBadges badges;

    @WireField(adapter = "com.swiggy.sand.badges.v1.BadgesEntityResponse#ADAPTER", jsonName = "badgesV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 61, tag = 62)
    private final BadgesEntityResponse badges_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "brandHeaderText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 76, tag = 77)
    @NotNull
    private final String brand_header_text;

    @WireField(adapter = "com.swiggy.presentation.food.v2.BrandPages#ADAPTER", jsonName = "brandPages", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 77, tag = 78)
    private final BrandPages brand_pages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "campaignId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 112, tag = 113)
    @NotNull
    private final String campaign_id;

    @WireField(adapter = "com.swiggy.storefront.checkout.foodbl.v1.DiscoverCartOrderabilityResponse#ADAPTER", jsonName = "cartOrderabilityNudgeBanner", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 84, tag = 85)
    private final DiscoverCartOrderabilityResponse cart_orderability_nudge_banner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "cloudinaryImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String cloudinary_image_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CategoryOrderValueConstraints#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 96, tag = 97)
    private final CategoryOrderValueConstraints constraints;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "costForTwo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String cost_for_two;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "costForTwoMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String cost_for_two_message;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CreatorContent#ADAPTER", jsonName = "creatorContents", label = WireField.Label.REPEATED, schemaIndex = 89, tag = 90)
    @NotNull
    private final List<CreatorContent> creator_contents;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 79, tag = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 11, tag = 12)
    @NotNull
    private final List<String> cuisines;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AdsUI#ADAPTER", jsonName = "differentiatedUi", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 82, tag = 83)
    private final AdsUI differentiated_ui;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "disableSearch", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 113, tag = Ed448PrivateKeyParameters.SIGNATURE_SIZE)
    private final boolean disable_search;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DisabledInfo#ADAPTER", jsonName = "disabledInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION, tag = 81)
    private final DisabledInfo disabled_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishStyle#ADAPTER", jsonName = "dishStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 120, tag = 121)
    private final DishStyle dish_style;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantDisplayType#ADAPTER", jsonName = "displayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 85, tag = 86)
    @NotNull
    private final RestaurantDisplayType display_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DynamicSla#ADAPTER", jsonName = "dynamicSla", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 134, tag = 135)
    private final DynamicSla dynamic_sla;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "enableMenuv2BulkEditQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 97, tag = 98)
    private final boolean enable_menuv2_bulk_edit_quantity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "enableWidgetBadges", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 127, tag = 128)
    private final boolean enable_widget_badges;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ExpectationNotifier#ADAPTER", jsonName = "expectationNotifiers", label = WireField.Label.REPEATED, schemaIndex = 57, tag = 58)
    @NotNull
    private final List<ExpectationNotifier> expectation_notifiers;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ExternalRatings#ADAPTER", jsonName = "externalRatings", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 101, tag = 102)
    private final ExternalRatings external_ratings;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 50, tag = 51)
    @NotNull
    private final String favorite;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final boolean favourite;

    @WireField(adapter = "com.swiggy.presentation.food.v2.FeaturedSectionInfo#ADAPTER", jsonName = "featuredSectionInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 111, tag = 112)
    private final FeaturedSectionInfo featured_section_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.FeeDetails#ADAPTER", jsonName = "feeDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final FeeDetails fee_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fullAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 42, tag = 43)
    @NotNull
    private final String full_address;

    @WireField(adapter = "com.swiggy.presentation.food.v2.GeneralPurposeInfo#ADAPTER", jsonName = "generalPurposeInfoList", label = WireField.Label.REPEATED, schemaIndex = 56, tag = 57)
    @NotNull
    private final List<GeneralPurposeInfo> general_purpose_info_list;

    @WireField(adapter = "com.swiggy.presentation.food.v2.GeneralPurposeOuterInfo#ADAPTER", jsonName = "generalPurposeInfoListV2", label = WireField.Label.REPEATED, schemaIndex = 59, tag = JPAKEParticipant.STATE_ROUND_3_CREATED)
    @NotNull
    private final List<GeneralPurposeOuterInfo> general_purpose_info_list_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasBestsellerItems", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 73, tag = 74)
    private final boolean has_bestseller_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasBoltItems", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 117, tag = 118)
    private final boolean has_bolt_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasGuiltfreeItems", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 74, tag = 75)
    private final boolean has_guiltfree_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasHealthyItems", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 69, tag = JPAKEParticipant.STATE_ROUND_3_VALIDATED)
    private final boolean has_healthy_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasKidscategoryItems", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 99, tag = 100)
    private final boolean has_kidscategory_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasStaticInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 118, tag = 119)
    private final boolean has_static_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasSurge", label = WireField.Label.OMIT_IDENTITY, schemaIndex = SkeinParameters.PARAM_TYPE_MESSAGE, tag = 49)
    private final boolean has_surge;

    @WireField(adapter = "com.swiggy.presentation.food.v2.HeaderBanner#ADAPTER", jsonName = "headerBanner", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 55, tag = 56)
    private final HeaderBanner header_banner;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HelpCard#ADAPTER", jsonName = "helpCard", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 95, tag = 96)
    private final HelpCard help_card;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideAdditionalOptions", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 115, tag = 116)
    private final boolean hide_additional_options;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideCuisines", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 135, tag = 136)
    private final boolean hide_cuisines;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideGroupOrder", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Ed448PrivateKeyParameters.SIGNATURE_SIZE, tag = 115)
    private final boolean hide_group_order;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideRatings", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 128, tag = 129)
    private final boolean hide_ratings;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isCafe", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 39, tag = 40)
    private final boolean is_cafe;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFestivePreorder", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 38, tag = 39)
    private final boolean is_festive_preorder;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isGuiltfreeBrand", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 75, tag = 76)
    private final boolean is_guiltfree_brand;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isNewlyOnboarded", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 88, tag = 89)
    private final boolean is_newly_onboarded;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isOpen", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 43, tag = 44)
    private final boolean is_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isPreorderable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 36, tag = 37)
    private final boolean is_preorderable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSlotInvalid", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 54, tag = 55)
    private final boolean is_slot_invalid;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemNudge#ADAPTER", jsonName = "itemNudges", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = JPAKEParticipant.STATE_ROUND_3_CREATED, tag = 61)
    @NotNull
    private final Map<String, ItemNudge> item_nudges;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantLabel#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 44, tag = 45)
    @NotNull
    private final List<RestaurantLabel> labels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "latLong", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 92, tag = 93)
    @NotNull
    private final String lat_long;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String locality;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 45, tag = 46)
    @NotNull
    private final String logo;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.LoyaltyDiscoverPresentationInfo#ADAPTER", jsonName = "loyaltyDiscoverPresentationInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 65, tag = 66)
    private final LoyaltyDiscoverPresentationInfo loyalty_discover_presentation_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MediaDetails#ADAPTER", jsonName = "mediaDetails", label = WireField.Label.REPEATED, schemaIndex = 86, tag = 87)
    @NotNull
    private final List<MediaDetails> media_details;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MenuHeaderLottie#ADAPTER", jsonName = "menuHeaderLottie", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 110, tag = 111)
    private final MenuHeaderLottie menu_header_lottie;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MenuPageDisplayType#ADAPTER", jsonName = "menuPageDisplayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, tag = PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE)
    @NotNull
    private final MenuPageDisplayType menu_page_display_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MenuScrollConfig#ADAPTER", jsonName = "menuScrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 121, tag = ModuleDescriptor.MODULE_VERSION)
    private final MenuScrollConfig menu_scroll_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "multiOutlet", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 30, tag = 31)
    private final boolean multi_outlet;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String name;

    @WireField(adapter = "com.swiggy.presentation.food.v2.NearestOutletNudge#ADAPTER", jsonName = "nearestOutletNudge", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 78, tag = 79)
    private final NearestOutletNudge nearest_outlet_nudge;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "newUserDefaultString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 33, tag = 34)
    @NotNull
    private final String new_user_default_string;

    @WireField(adapter = "com.swiggy.presentation.food.v2.NudgeBanner#ADAPTER", jsonName = "nudgeBanners", label = WireField.Label.REPEATED, schemaIndex = 53, tag = 54)
    @NotNull
    private final List<NudgeBanner> nudge_banners;

    @WireField(adapter = "com.swiggy.presentation.food.v2.OfferCommsStyle#ADAPTER", jsonName = "offerCommsStyle", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE, tag = PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE)
    @NotNull
    private final Map<String, OfferCommsStyle> offer_comms_style;

    @WireField(adapter = "com.swiggy.presentation.food.v2.OrderabilityCommunication#ADAPTER", jsonName = "orderabilityCommunication", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 72, tag = 73)
    private final OrderabilityCommunication orderability_communication;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "parentId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final long parent_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 130, tag = 131)
    @NotNull
    private final String phone;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "pocketHeroCartType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 109, tag = 110)
    @NotNull
    private final String pocket_hero_cart_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PocketHeroMenuHeaderDropDown#ADAPTER", jsonName = "pocketHeroMenuDropdown", label = WireField.Label.OMIT_IDENTITY, schemaIndex = PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, tag = PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE)
    private final PocketHeroMenuHeaderDropDown pocket_hero_menu_dropdown;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PocketHeroMenuHeaderPopUp#ADAPTER", jsonName = "pocketHeroMenuPopup", label = WireField.Label.OMIT_IDENTITY, schemaIndex = PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, tag = 109)
    private final PocketHeroMenuHeaderPopUp pocket_hero_menu_popup;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PocketHeroToolTip#ADAPTER", jsonName = "pocketHeroToolTip", label = WireField.Label.OMIT_IDENTITY, schemaIndex = PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE, tag = PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE)
    private final PocketHeroToolTip pocket_hero_tool_tip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "postalCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 131, tag = 132)
    @NotNull
    private final String postal_code;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PreNudgeBanner#ADAPTER", jsonName = "preNudgeBanners", label = WireField.Label.REPEATED, schemaIndex = 133, tag = 134)
    @NotNull
    private final List<PreNudgeBanner> pre_nudge_banners;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PreOrderSlot#ADAPTER", jsonName = "preOrderSlot", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 37, tag = 38)
    private final PreOrderSlot pre_order_slot;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PriceComparisonComms#ADAPTER", jsonName = "priceComparisonComms", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 125, tag = 126)
    private final PriceComparisonComms price_comparison_comms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    private final boolean promoted;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RatingDisposition#ADAPTER", jsonName = "ratingDispositionList", label = WireField.Label.REPEATED, schemaIndex = 34, tag = InputImage.IMAGE_FORMAT_YUV_420_888)
    @NotNull
    private final List<RatingDisposition> rating_disposition_list;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RatingSlab#ADAPTER", jsonName = "ratingSlab", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 66, tag = 67)
    @NotNull
    private final RatingSlab rating_slab;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RatingsDisplayPreference#ADAPTER", jsonName = "ratingsDisplayPreference", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 102, tag = PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE)
    @NotNull
    private final RatingsDisplayPreference ratings_display_preference;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RatingsPresentationConfig#ADAPTER", jsonName = "ratingsPresentationConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = ModuleDescriptor.MODULE_VERSION, tag = BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU)
    private final RatingsPresentationConfig ratings_presentation_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "readReviewsCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 81, tag = 82)
    private final Cta read_reviews_cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "requestContexts", label = WireField.Label.REPEATED, schemaIndex = 116, tag = 117)
    @NotNull
    private final List<String> request_contexts;

    @WireField(adapter = "com.swiggy.ordercategoryservice.v1.RestaurantCategory#ADAPTER", jsonName = "restaurantCategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = JPAKEParticipant.STATE_ROUND_3_VALIDATED, tag = 71)
    @NotNull
    private final RestaurantCategory restaurant_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "restaurantDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 94, tag = 95)
    @NotNull
    private final String restaurant_description;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantFooterInfo#ADAPTER", jsonName = "restaurantFooterInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 124, tag = 125)
    private final RestaurantFooterInfo restaurant_footer_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantOfferPresentationInfo#ADAPTER", jsonName = "restaurantOfferPresentationInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 98, tag = 99)
    private final RestaurantOfferPresentationInfo restaurant_offer_presentation_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ReviewsSummary#ADAPTER", jsonName = "reviewsSummary", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 83, tag = 84)
    private final ReviewsSummary reviews_summary;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Ribbon#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 28, tag = 29)
    @NotNull
    private final List<Ribbon> ribbon;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RxPersonalizedMarker#ADAPTER", jsonName = "rxPersonalizedMarker", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 93, tag = 94)
    private final RxPersonalizedMarker rx_personalized_marker;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 26)
    private final boolean select;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ShowAllOutlet#ADAPTER", jsonName = "showAllOutlet", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 87, tag = 88)
    private final ShowAllOutlet show_all_outlet;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showEoOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU, tag = 124)
    private final boolean show_eo_offer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "similarRestaurantAvailable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 51, tag = 52)
    @NotNull
    private final String similar_restaurant_available;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantSla#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    private final RestaurantSla sla;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
    private final boolean sld;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "slugString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 30)
    @NotNull
    private final String slug_string;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantSlugs#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final RestaurantSlugs slugs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 132, tag = 133)
    @NotNull
    private final String state;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StaticRestaurantInfo#ADAPTER", jsonName = "staticInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 119, tag = 120)
    private final StaticRestaurantInfo static_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantTakeawayInfo#ADAPTER", jsonName = "takeawayInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 40, tag = RequestError.NO_DEV_KEY)
    private final RestaurantTakeawayInfo takeaway_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "thirdPartyAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 31, tag = 32)
    private final boolean third_party_address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "thirdPartyVendor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 32, tag = 33)
    @NotNull
    private final String third_party_vendor;

    @WireField(adapter = "com.swiggy.presentation.food.v2.TimingsInfo#ADAPTER", jsonName = "timingsInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 129, tag = 130)
    private final TimingsInfo timings_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ToolTip#ADAPTER", jsonName = "toolTip", label = WireField.Label.OMIT_IDENTITY, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
    private final ToolTip tool_tip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "totalRatings", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 46, tag = 47)
    private final int total_ratings;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "totalRatingsString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final String total_ratings_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tradeCampaignHeaders", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 52, tag = 53)
    @NotNull
    private final String trade_campaign_headers;

    @WireField(adapter = "com.swiggy.presentation.food.v2.TradeCampaignHeader#ADAPTER", jsonName = "tradeCampaignHeadersV2", label = WireField.Label.REPEATED, schemaIndex = 58, tag = 59)
    @NotNull
    private final List<TradeCampaignHeader> trade_campaign_headers_v2;

    @WireField(adapter = "com.swiggy.presentation.food.v2.TrainOrderDetails#ADAPTER", jsonName = "trainOrderDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 100, tag = 101)
    private final TrainOrderDetails train_order_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 49, tag = 50)
    @NotNull
    private final String type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "uniqueId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String unique_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unorderableMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = RequestError.NO_DEV_KEY, tag = 42)
    @NotNull
    private final String unorderable_message;

    @WireField(adapter = "com.swiggy.presentation.food.v2.UserLastRatingDetails#ADAPTER", jsonName = "userLastRatingDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = InputImage.IMAGE_FORMAT_YUV_420_888, tag = 36)
    private final UserLastRatingDetails user_last_rating_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final boolean veg;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PositionedWidgetBadgeList#ADAPTER", jsonName = "widgetBadges", label = WireField.Label.REPEATED, schemaIndex = 126, tag = 127)
    @NotNull
    private final List<PositionedWidgetBadgeList> widget_badges;

    /* JADX WARN: Illegal instructions before constructor call */
    public RestaurantInfo(String str, String str2, String str3, RestaurantSlugs restaurantSlugs, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, float f2, boolean z, boolean z2, FeeDetails feeDetails, long j2, String str11, String str12, boolean z3, String str13, RestaurantSla restaurantSla, RestaurantAvailability restaurantAvailability, AggregatedDiscountInfo aggregatedDiscountInfo, RestaurantBadges restaurantBadges, boolean z4, boolean z5, ToolTip toolTip, List list2, String str14, boolean z6, boolean z7, String str15, String str16, List list3, UserLastRatingDetails userLastRatingDetails, boolean z8, PreOrderSlot preOrderSlot, boolean z9, boolean z10, RestaurantTakeawayInfo restaurantTakeawayInfo, String str17, String str18, boolean z11, List list4, String str19, int i2, AggregatedDiscountInfo aggregatedDiscountInfo2, boolean z12, String str20, String str21, String str22, String str23, List list5, boolean z13, HeaderBanner headerBanner, List list6, List list7, List list8, List list9, Map map, BadgesEntityResponse badgesEntityResponse, String str24, Accessibility accessibility, AggregatedDiscountInfoV3 aggregatedDiscountInfoV3, LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo, RatingSlab ratingSlab, String str25, List list10, boolean z14, RestaurantCategory restaurantCategory, String str26, OrderabilityCommunication orderabilityCommunication, boolean z15, boolean z16, boolean z17, String str27, BrandPages brandPages, NearestOutletNudge nearestOutletNudge, Cta cta, DisabledInfo disabledInfo, Cta cta2, AdsUI adsUI, ReviewsSummary reviewsSummary, DiscoverCartOrderabilityResponse discoverCartOrderabilityResponse, RestaurantDisplayType restaurantDisplayType, List list11, ShowAllOutlet showAllOutlet, boolean z18, List list12, AggregatedDiscountInfoV4 aggregatedDiscountInfoV4, String str28, String str29, RxPersonalizedMarker rxPersonalizedMarker, String str30, HelpCard helpCard, CategoryOrderValueConstraints categoryOrderValueConstraints, boolean z19, RestaurantOfferPresentationInfo restaurantOfferPresentationInfo, boolean z20, TrainOrderDetails trainOrderDetails, ExternalRatings externalRatings, RatingsDisplayPreference ratingsDisplayPreference, BackgroundImageOverlayInfo backgroundImageOverlayInfo, PocketHeroMenuHeaderDropDown pocketHeroMenuHeaderDropDown, PocketHeroToolTip pocketHeroToolTip, Map map2, MenuPageDisplayType menuPageDisplayType, PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp, String str31, MenuHeaderLottie menuHeaderLottie, FeaturedSectionInfo featuredSectionInfo, String str32, boolean z21, boolean z22, boolean z23, List list13, boolean z24, boolean z25, StaticRestaurantInfo staticRestaurantInfo, DishStyle dishStyle, MenuScrollConfig menuScrollConfig, RatingsPresentationConfig ratingsPresentationConfig, boolean z26, RestaurantFooterInfo restaurantFooterInfo, PriceComparisonComms priceComparisonComms, List list14, boolean z27, boolean z28, TimingsInfo timingsInfo, String str33, String str34, String str35, List list15, DynamicSla dynamicSla, boolean z29, ByteString byteString, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        String str36 = (i3 & 1) != 0 ? "" : str;
        String str37 = (i3 & 2) != 0 ? "" : str2;
        String str38 = (i3 & 4) != 0 ? "" : str3;
        RestaurantSlugs restaurantSlugs2 = (i3 & 8) != 0 ? null : restaurantSlugs;
        String str39 = (i3 & 16) != 0 ? "" : str4;
        String str40 = (i3 & 32) != 0 ? "" : str5;
        String str41 = (i3 & 64) != 0 ? "" : str6;
        String str42 = (i3 & 128) != 0 ? "" : str7;
        String str43 = (i3 & 256) != 0 ? "" : str8;
        String str44 = (i3 & 512) != 0 ? "" : str9;
        String str45 = str36;
        String str46 = (i3 & 1024) != 0 ? "" : str10;
        List list16 = (i3 & Barcode.FORMAT_PDF417) != 0 ? EmptyList.f87280a : list;
        float f3 = (i3 & 4096) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2;
        boolean z30 = (i3 & 8192) != 0 ? false : z;
        boolean z31 = (i3 & 16384) != 0 ? false : z2;
        FeeDetails feeDetails2 = (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : feeDetails;
        long j3 = (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? 0L : j2;
        String str47 = (i3 & 131072) != 0 ? "" : str11;
        String str48 = (i3 & 262144) != 0 ? "" : str12;
        boolean z32 = (i3 & 524288) != 0 ? false : z3;
        String str49 = (i3 & 1048576) != 0 ? "" : str13;
        RestaurantSla restaurantSla2 = (i3 & 2097152) != 0 ? null : restaurantSla;
        RestaurantAvailability restaurantAvailability2 = (i3 & 4194304) != 0 ? null : restaurantAvailability;
        AggregatedDiscountInfo aggregatedDiscountInfo3 = (i3 & 8388608) != 0 ? null : aggregatedDiscountInfo;
        RestaurantBadges restaurantBadges2 = (i3 & 16777216) != 0 ? null : restaurantBadges;
        boolean z33 = (i3 & 33554432) != 0 ? false : z4;
        boolean z34 = (i3 & 67108864) != 0 ? false : z5;
        ToolTip toolTip2 = (i3 & 134217728) != 0 ? null : toolTip;
        List list17 = (i3 & 268435456) != 0 ? EmptyList.f87280a : list2;
        String str50 = (i3 & 536870912) != 0 ? "" : str14;
        boolean z35 = (i3 & 1073741824) != 0 ? false : z6;
        boolean z36 = (i3 & Integer.MIN_VALUE) != 0 ? false : z7;
        String str51 = (i4 & 1) != 0 ? "" : str15;
        String str52 = (i4 & 2) != 0 ? "" : str16;
        List list18 = (i4 & 4) != 0 ? EmptyList.f87280a : list3;
        UserLastRatingDetails userLastRatingDetails2 = (i4 & 8) != 0 ? null : userLastRatingDetails;
        boolean z37 = (i4 & 16) != 0 ? false : z8;
        PreOrderSlot preOrderSlot2 = (i4 & 32) != 0 ? null : preOrderSlot;
        boolean z38 = (i4 & 64) != 0 ? false : z9;
        boolean z39 = z36;
        boolean z40 = (i4 & 128) != 0 ? false : z10;
        RestaurantTakeawayInfo restaurantTakeawayInfo2 = (i4 & 256) != 0 ? null : restaurantTakeawayInfo;
        String str53 = (i4 & 512) != 0 ? "" : str17;
        String str54 = (i4 & 1024) != 0 ? "" : str18;
        boolean z41 = (i4 & Barcode.FORMAT_PDF417) != 0 ? false : z11;
        List list19 = (i4 & 4096) != 0 ? EmptyList.f87280a : list4;
        String str55 = (i4 & 8192) != 0 ? "" : str19;
        int i8 = (i4 & 16384) != 0 ? 0 : i2;
        AggregatedDiscountInfo aggregatedDiscountInfo4 = (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : aggregatedDiscountInfo2;
        boolean z42 = (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? false : z12;
        String str56 = (i4 & 131072) != 0 ? "" : str20;
        String str57 = (i4 & 262144) != 0 ? "" : str21;
        String str58 = (i4 & 524288) != 0 ? "" : str22;
        String str59 = (i4 & 1048576) != 0 ? "" : str23;
        List list20 = (i4 & 2097152) != 0 ? EmptyList.f87280a : list5;
        boolean z43 = (i4 & 4194304) != 0 ? false : z13;
        HeaderBanner headerBanner2 = (i4 & 8388608) != 0 ? null : headerBanner;
        List list21 = (i4 & 16777216) != 0 ? EmptyList.f87280a : list6;
        List list22 = (i4 & 33554432) != 0 ? EmptyList.f87280a : list7;
        List list23 = (i4 & 67108864) != 0 ? EmptyList.f87280a : list8;
        List list24 = (i4 & 134217728) != 0 ? EmptyList.f87280a : list9;
        Map mapC = (i4 & 268435456) != 0 ? kotlin.collections.p0.c() : map;
        BadgesEntityResponse badgesEntityResponse2 = (i4 & 536870912) != 0 ? null : badgesEntityResponse;
        String str60 = (i4 & 1073741824) != 0 ? "" : str24;
        Accessibility accessibility2 = (i4 & Integer.MIN_VALUE) != 0 ? null : accessibility;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV5 = (i5 & 1) != 0 ? null : aggregatedDiscountInfoV3;
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo2 = (i5 & 2) != 0 ? null : loyaltyDiscoverPresentationInfo;
        RatingSlab ratingSlab2 = (i5 & 4) != 0 ? RatingSlab.RATING_SLAB_INVALID.INSTANCE : ratingSlab;
        String str61 = (i5 & 8) != 0 ? "" : str25;
        List list25 = (i5 & 16) != 0 ? EmptyList.f87280a : list10;
        boolean z44 = (i5 & 32) != 0 ? false : z14;
        RestaurantCategory restaurantCategory2 = (i5 & 64) != 0 ? RestaurantCategory.RESTAURANT_CATEGORY_INVALID.INSTANCE : restaurantCategory;
        int i9 = i8;
        String str62 = (i5 & 128) != 0 ? "" : str26;
        OrderabilityCommunication orderabilityCommunication2 = (i5 & 256) != 0 ? null : orderabilityCommunication;
        boolean z45 = (i5 & 512) != 0 ? false : z15;
        boolean z46 = (i5 & 1024) != 0 ? false : z16;
        boolean z47 = (i5 & Barcode.FORMAT_PDF417) != 0 ? false : z17;
        String str63 = (i5 & 4096) != 0 ? "" : str27;
        BrandPages brandPages2 = (i5 & 8192) != 0 ? null : brandPages;
        NearestOutletNudge nearestOutletNudge2 = (i5 & 16384) != 0 ? null : nearestOutletNudge;
        this(str45, str37, str38, restaurantSlugs2, str39, str40, str41, str42, str43, str44, str46, list16, f3, z30, z31, feeDetails2, j3, str47, str48, z32, str49, restaurantSla2, restaurantAvailability2, aggregatedDiscountInfo3, restaurantBadges2, z33, z34, toolTip2, list17, str50, z35, z39, str51, str52, list18, userLastRatingDetails2, z37, preOrderSlot2, z38, z40, restaurantTakeawayInfo2, str53, str54, z41, list19, str55, i9, aggregatedDiscountInfo4, z42, str56, str57, str58, str59, list20, z43, headerBanner2, list21, list22, list23, list24, mapC, badgesEntityResponse2, str60, accessibility2, aggregatedDiscountInfoV5, loyaltyDiscoverPresentationInfo2, ratingSlab2, str61, list25, z44, restaurantCategory2, str62, orderabilityCommunication2, z45, z46, z47, str63, brandPages2, nearestOutletNudge2, (i5 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : cta, (i5 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : disabledInfo, (i5 & 131072) != 0 ? null : cta2, (i5 & 262144) != 0 ? null : adsUI, (i5 & 524288) != 0 ? null : reviewsSummary, (i5 & 1048576) != 0 ? null : discoverCartOrderabilityResponse, (i5 & 2097152) != 0 ? RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE : restaurantDisplayType, (i5 & 4194304) != 0 ? EmptyList.f87280a : list11, (i5 & 8388608) != 0 ? null : showAllOutlet, (i5 & 16777216) != 0 ? false : z18, (i5 & 33554432) != 0 ? EmptyList.f87280a : list12, (i5 & 67108864) != 0 ? null : aggregatedDiscountInfoV4, (i5 & 134217728) != 0 ? "" : str28, (i5 & 268435456) != 0 ? "" : str29, (i5 & 536870912) != 0 ? null : rxPersonalizedMarker, (i5 & 1073741824) != 0 ? "" : str30, (i5 & Integer.MIN_VALUE) != 0 ? null : helpCard, (i6 & 1) != 0 ? null : categoryOrderValueConstraints, (i6 & 2) != 0 ? false : z19, (i6 & 4) != 0 ? null : restaurantOfferPresentationInfo, (i6 & 8) != 0 ? false : z20, (i6 & 16) != 0 ? null : trainOrderDetails, (i6 & 32) != 0 ? null : externalRatings, (i6 & 64) != 0 ? RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_INVALID.INSTANCE : ratingsDisplayPreference, (i6 & 128) != 0 ? null : backgroundImageOverlayInfo, (i6 & 256) != 0 ? null : pocketHeroMenuHeaderDropDown, (i6 & 512) != 0 ? null : pocketHeroToolTip, (i6 & 1024) != 0 ? kotlin.collections.p0.c() : map2, (i6 & Barcode.FORMAT_PDF417) != 0 ? MenuPageDisplayType.MENU_PAGE_DISPLAY_TYPE_INVALID.INSTANCE : menuPageDisplayType, (i6 & 4096) != 0 ? null : pocketHeroMenuHeaderPopUp, (i6 & 8192) != 0 ? "" : str31, (i6 & 16384) != 0 ? null : menuHeaderLottie, (i6 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : featuredSectionInfo, (i6 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str32, (i6 & 131072) != 0 ? false : z21, (i6 & 262144) != 0 ? false : z22, (i6 & 524288) != 0 ? false : z23, (i6 & 1048576) != 0 ? EmptyList.f87280a : list13, (i6 & 2097152) != 0 ? false : z24, (i6 & 4194304) != 0 ? false : z25, (i6 & 8388608) != 0 ? null : staticRestaurantInfo, (i6 & 16777216) != 0 ? null : dishStyle, (i6 & 33554432) != 0 ? null : menuScrollConfig, (i6 & 67108864) != 0 ? null : ratingsPresentationConfig, (i6 & 134217728) != 0 ? false : z26, (i6 & 268435456) != 0 ? null : restaurantFooterInfo, (i6 & 536870912) != 0 ? null : priceComparisonComms, (i6 & 1073741824) != 0 ? EmptyList.f87280a : list14, (i6 & Integer.MIN_VALUE) != 0 ? false : z27, (i7 & 1) != 0 ? false : z28, (i7 & 2) != 0 ? null : timingsInfo, (i7 & 4) != 0 ? "" : str33, (i7 & 8) != 0 ? "" : str34, (i7 & 16) == 0 ? str35 : "", (i7 & 32) != 0 ? EmptyList.f87280a : list15, (i7 & 64) != 0 ? null : dynamicSla, (i7 & 128) == 0 ? z29 : false, (i7 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static RestaurantInfo a(RestaurantInfo restaurantInfo, RestaurantSlugs restaurantSlugs, FeeDetails feeDetails, RestaurantSla restaurantSla, RestaurantAvailability restaurantAvailability, AggregatedDiscountInfo aggregatedDiscountInfo, RestaurantBadges restaurantBadges, ToolTip toolTip, List list, List list2, UserLastRatingDetails userLastRatingDetails, PreOrderSlot preOrderSlot, RestaurantTakeawayInfo restaurantTakeawayInfo, List list3, AggregatedDiscountInfo aggregatedDiscountInfo2, List list4, HeaderBanner headerBanner, List list5, List list6, List list7, List list8, Map map, BadgesEntityResponse badgesEntityResponse, Accessibility accessibility, AggregatedDiscountInfoV3 aggregatedDiscountInfoV3, LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo, List list9, OrderabilityCommunication orderabilityCommunication, BrandPages brandPages, NearestOutletNudge nearestOutletNudge, Cta cta, DisabledInfo disabledInfo, Cta cta2, AdsUI adsUI, ReviewsSummary reviewsSummary, DiscoverCartOrderabilityResponse discoverCartOrderabilityResponse, List list10, ShowAllOutlet showAllOutlet, List list11, AggregatedDiscountInfoV4 aggregatedDiscountInfoV4, RxPersonalizedMarker rxPersonalizedMarker, HelpCard helpCard, CategoryOrderValueConstraints categoryOrderValueConstraints, RestaurantOfferPresentationInfo restaurantOfferPresentationInfo, TrainOrderDetails trainOrderDetails, ExternalRatings externalRatings, BackgroundImageOverlayInfo backgroundImageOverlayInfo, PocketHeroMenuHeaderDropDown pocketHeroMenuHeaderDropDown, PocketHeroToolTip pocketHeroToolTip, Map map2, PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp, MenuHeaderLottie menuHeaderLottie, FeaturedSectionInfo featuredSectionInfo, StaticRestaurantInfo staticRestaurantInfo, DishStyle dishStyle, MenuScrollConfig menuScrollConfig, RatingsPresentationConfig ratingsPresentationConfig, RestaurantFooterInfo restaurantFooterInfo, PriceComparisonComms priceComparisonComms, List list12, TimingsInfo timingsInfo, List list13, DynamicSla dynamicSla, ByteString byteString) {
        String str = restaurantInfo.id;
        String str2 = restaurantInfo.name;
        String str3 = restaurantInfo.city;
        String str4 = restaurantInfo.unique_id;
        String str5 = restaurantInfo.cloudinary_image_id;
        String str6 = restaurantInfo.address;
        String str7 = restaurantInfo.locality;
        String str8 = restaurantInfo.area_name;
        String str9 = restaurantInfo.cost_for_two;
        String str10 = restaurantInfo.cost_for_two_message;
        List<String> list14 = restaurantInfo.cuisines;
        float f2 = restaurantInfo.avg_rating;
        boolean z = restaurantInfo.veg;
        boolean z2 = restaurantInfo.favourite;
        long j2 = restaurantInfo.parent_id;
        String str11 = restaurantInfo.avg_rating_string;
        String str12 = restaurantInfo.total_ratings_string;
        boolean z3 = restaurantInfo.promoted;
        String str13 = restaurantInfo.ad_tracking_id;
        boolean z4 = restaurantInfo.select;
        boolean z5 = restaurantInfo.sld;
        String str14 = restaurantInfo.slug_string;
        boolean z6 = restaurantInfo.multi_outlet;
        boolean z7 = restaurantInfo.third_party_address;
        String str15 = restaurantInfo.third_party_vendor;
        String str16 = restaurantInfo.new_user_default_string;
        boolean z8 = restaurantInfo.is_preorderable;
        boolean z9 = restaurantInfo.is_festive_preorder;
        boolean z10 = restaurantInfo.is_cafe;
        String str17 = restaurantInfo.unorderable_message;
        String str18 = restaurantInfo.full_address;
        boolean z11 = restaurantInfo.is_open;
        String str19 = restaurantInfo.logo;
        int i2 = restaurantInfo.total_ratings;
        boolean z12 = restaurantInfo.has_surge;
        String str20 = restaurantInfo.type;
        String str21 = restaurantInfo.favorite;
        String str22 = restaurantInfo.similar_restaurant_available;
        String str23 = restaurantInfo.trade_campaign_headers;
        boolean z13 = restaurantInfo.is_slot_invalid;
        String str24 = restaurantInfo.alt_text;
        RatingSlab ratingSlab = restaurantInfo.rating_slab;
        String str25 = restaurantInfo.availability_serviceability_message;
        boolean z14 = restaurantInfo.has_healthy_items;
        RestaurantCategory restaurantCategory = restaurantInfo.restaurant_category;
        String str26 = restaurantInfo.background_image;
        boolean z15 = restaurantInfo.has_bestseller_items;
        boolean z16 = restaurantInfo.has_guiltfree_items;
        boolean z17 = restaurantInfo.is_guiltfree_brand;
        String str27 = restaurantInfo.brand_header_text;
        RestaurantDisplayType restaurantDisplayType = restaurantInfo.display_type;
        boolean z18 = restaurantInfo.is_newly_onboarded;
        String str28 = restaurantInfo.area_postal_code;
        String str29 = restaurantInfo.lat_long;
        String str30 = restaurantInfo.restaurant_description;
        boolean z19 = restaurantInfo.enable_menuv2_bulk_edit_quantity;
        boolean z20 = restaurantInfo.has_kidscategory_items;
        RatingsDisplayPreference ratingsDisplayPreference = restaurantInfo.ratings_display_preference;
        MenuPageDisplayType menuPageDisplayType = restaurantInfo.menu_page_display_type;
        String str31 = restaurantInfo.pocket_hero_cart_type;
        String str32 = restaurantInfo.campaign_id;
        boolean z21 = restaurantInfo.disable_search;
        boolean z22 = restaurantInfo.hide_group_order;
        boolean z23 = restaurantInfo.hide_additional_options;
        List<String> list15 = restaurantInfo.request_contexts;
        boolean z24 = restaurantInfo.has_bolt_items;
        boolean z25 = restaurantInfo.has_static_info;
        boolean z26 = restaurantInfo.show_eo_offer;
        boolean z27 = restaurantInfo.enable_widget_badges;
        boolean z28 = restaurantInfo.hide_ratings;
        String str33 = restaurantInfo.phone;
        String str34 = restaurantInfo.postal_code;
        String str35 = restaurantInfo.state;
        boolean z29 = restaurantInfo.hide_cuisines;
        restaurantInfo.getClass();
        return new RestaurantInfo(str, str2, str3, restaurantSlugs, str4, str5, str6, str7, str8, str9, str10, list14, f2, z, z2, feeDetails, j2, str11, str12, z3, str13, restaurantSla, restaurantAvailability, aggregatedDiscountInfo, restaurantBadges, z4, z5, toolTip, list, str14, z6, z7, str15, str16, list2, userLastRatingDetails, z8, preOrderSlot, z9, z10, restaurantTakeawayInfo, str17, str18, z11, list3, str19, i2, aggregatedDiscountInfo2, z12, str20, str21, str22, str23, list4, z13, headerBanner, list5, list6, list7, list8, map, badgesEntityResponse, str24, accessibility, aggregatedDiscountInfoV3, loyaltyDiscoverPresentationInfo, ratingSlab, str25, list9, z14, restaurantCategory, str26, orderabilityCommunication, z15, z16, z17, str27, brandPages, nearestOutletNudge, cta, disabledInfo, cta2, adsUI, reviewsSummary, discoverCartOrderabilityResponse, restaurantDisplayType, list10, showAllOutlet, z18, list11, aggregatedDiscountInfoV4, str28, str29, rxPersonalizedMarker, str30, helpCard, categoryOrderValueConstraints, z19, restaurantOfferPresentationInfo, z20, trainOrderDetails, externalRatings, ratingsDisplayPreference, backgroundImageOverlayInfo, pocketHeroMenuHeaderDropDown, pocketHeroToolTip, map2, menuPageDisplayType, pocketHeroMenuHeaderPopUp, str31, menuHeaderLottie, featuredSectionInfo, str32, z21, z22, z23, list15, z24, z25, staticRestaurantInfo, dishStyle, menuScrollConfig, ratingsPresentationConfig, z26, restaurantFooterInfo, priceComparisonComms, list12, z27, z28, timingsInfo, str33, str34, str35, list13, dynamicSla, z29, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getFavorite$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getGeneral_purpose_info_list$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getPocket_hero_menu_dropdown$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getTrade_campaign_headers$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestaurantInfo)) {
            return false;
        }
        RestaurantInfo restaurantInfo = (RestaurantInfo) obj;
        return Intrinsics.e(unknownFields(), restaurantInfo.unknownFields()) && Intrinsics.e(this.id, restaurantInfo.id) && Intrinsics.e(this.name, restaurantInfo.name) && Intrinsics.e(this.city, restaurantInfo.city) && Intrinsics.e(this.slugs, restaurantInfo.slugs) && Intrinsics.e(this.unique_id, restaurantInfo.unique_id) && Intrinsics.e(this.cloudinary_image_id, restaurantInfo.cloudinary_image_id) && Intrinsics.e(this.address, restaurantInfo.address) && Intrinsics.e(this.locality, restaurantInfo.locality) && Intrinsics.e(this.area_name, restaurantInfo.area_name) && Intrinsics.e(this.cost_for_two, restaurantInfo.cost_for_two) && Intrinsics.e(this.cost_for_two_message, restaurantInfo.cost_for_two_message) && Intrinsics.e(this.cuisines, restaurantInfo.cuisines) && this.avg_rating == restaurantInfo.avg_rating && this.veg == restaurantInfo.veg && this.favourite == restaurantInfo.favourite && Intrinsics.e(this.fee_details, restaurantInfo.fee_details) && this.parent_id == restaurantInfo.parent_id && Intrinsics.e(this.avg_rating_string, restaurantInfo.avg_rating_string) && Intrinsics.e(this.total_ratings_string, restaurantInfo.total_ratings_string) && this.promoted == restaurantInfo.promoted && Intrinsics.e(this.ad_tracking_id, restaurantInfo.ad_tracking_id) && Intrinsics.e(this.sla, restaurantInfo.sla) && Intrinsics.e(this.availability, restaurantInfo.availability) && Intrinsics.e(this.aggregated_discount_info, restaurantInfo.aggregated_discount_info) && Intrinsics.e(this.badges, restaurantInfo.badges) && this.select == restaurantInfo.select && this.sld == restaurantInfo.sld && Intrinsics.e(this.tool_tip, restaurantInfo.tool_tip) && Intrinsics.e(this.ribbon, restaurantInfo.ribbon) && Intrinsics.e(this.slug_string, restaurantInfo.slug_string) && this.multi_outlet == restaurantInfo.multi_outlet && this.third_party_address == restaurantInfo.third_party_address && Intrinsics.e(this.third_party_vendor, restaurantInfo.third_party_vendor) && Intrinsics.e(this.new_user_default_string, restaurantInfo.new_user_default_string) && Intrinsics.e(this.rating_disposition_list, restaurantInfo.rating_disposition_list) && Intrinsics.e(this.user_last_rating_details, restaurantInfo.user_last_rating_details) && this.is_preorderable == restaurantInfo.is_preorderable && Intrinsics.e(this.pre_order_slot, restaurantInfo.pre_order_slot) && this.is_festive_preorder == restaurantInfo.is_festive_preorder && this.is_cafe == restaurantInfo.is_cafe && Intrinsics.e(this.takeaway_info, restaurantInfo.takeaway_info) && Intrinsics.e(this.unorderable_message, restaurantInfo.unorderable_message) && Intrinsics.e(this.full_address, restaurantInfo.full_address) && this.is_open == restaurantInfo.is_open && Intrinsics.e(this.labels, restaurantInfo.labels) && Intrinsics.e(this.logo, restaurantInfo.logo) && this.total_ratings == restaurantInfo.total_ratings && Intrinsics.e(this.aggregated_discount_info_v2, restaurantInfo.aggregated_discount_info_v2) && this.has_surge == restaurantInfo.has_surge && Intrinsics.e(this.type, restaurantInfo.type) && Intrinsics.e(this.favorite, restaurantInfo.favorite) && Intrinsics.e(this.similar_restaurant_available, restaurantInfo.similar_restaurant_available) && Intrinsics.e(this.trade_campaign_headers, restaurantInfo.trade_campaign_headers) && Intrinsics.e(this.nudge_banners, restaurantInfo.nudge_banners) && this.is_slot_invalid == restaurantInfo.is_slot_invalid && Intrinsics.e(this.header_banner, restaurantInfo.header_banner) && Intrinsics.e(this.general_purpose_info_list, restaurantInfo.general_purpose_info_list) && Intrinsics.e(this.expectation_notifiers, restaurantInfo.expectation_notifiers) && Intrinsics.e(this.trade_campaign_headers_v2, restaurantInfo.trade_campaign_headers_v2) && Intrinsics.e(this.general_purpose_info_list_v2, restaurantInfo.general_purpose_info_list_v2) && Intrinsics.e(this.item_nudges, restaurantInfo.item_nudges) && Intrinsics.e(this.badges_v2, restaurantInfo.badges_v2) && Intrinsics.e(this.alt_text, restaurantInfo.alt_text) && Intrinsics.e(this.accessibility, restaurantInfo.accessibility) && Intrinsics.e(this.aggregated_discount_info_v3, restaurantInfo.aggregated_discount_info_v3) && Intrinsics.e(this.loyalty_discover_presentation_info, restaurantInfo.loyalty_discover_presentation_info) && Intrinsics.e(this.rating_slab, restaurantInfo.rating_slab) && Intrinsics.e(this.availability_serviceability_message, restaurantInfo.availability_serviceability_message) && Intrinsics.e(this.attributes, restaurantInfo.attributes) && this.has_healthy_items == restaurantInfo.has_healthy_items && Intrinsics.e(this.restaurant_category, restaurantInfo.restaurant_category) && Intrinsics.e(this.background_image, restaurantInfo.background_image) && Intrinsics.e(this.orderability_communication, restaurantInfo.orderability_communication) && this.has_bestseller_items == restaurantInfo.has_bestseller_items && this.has_guiltfree_items == restaurantInfo.has_guiltfree_items && this.is_guiltfree_brand == restaurantInfo.is_guiltfree_brand && Intrinsics.e(this.brand_header_text, restaurantInfo.brand_header_text) && Intrinsics.e(this.brand_pages, restaurantInfo.brand_pages) && Intrinsics.e(this.nearest_outlet_nudge, restaurantInfo.nearest_outlet_nudge) && Intrinsics.e(this.cta, restaurantInfo.cta) && Intrinsics.e(this.disabled_info, restaurantInfo.disabled_info) && Intrinsics.e(this.read_reviews_cta, restaurantInfo.read_reviews_cta) && Intrinsics.e(this.differentiated_ui, restaurantInfo.differentiated_ui) && Intrinsics.e(this.reviews_summary, restaurantInfo.reviews_summary) && Intrinsics.e(this.cart_orderability_nudge_banner, restaurantInfo.cart_orderability_nudge_banner) && Intrinsics.e(this.display_type, restaurantInfo.display_type) && Intrinsics.e(this.media_details, restaurantInfo.media_details) && Intrinsics.e(this.show_all_outlet, restaurantInfo.show_all_outlet) && this.is_newly_onboarded == restaurantInfo.is_newly_onboarded && Intrinsics.e(this.creator_contents, restaurantInfo.creator_contents) && Intrinsics.e(this.aggregated_discount_info_v4, restaurantInfo.aggregated_discount_info_v4) && Intrinsics.e(this.area_postal_code, restaurantInfo.area_postal_code) && Intrinsics.e(this.lat_long, restaurantInfo.lat_long) && Intrinsics.e(this.rx_personalized_marker, restaurantInfo.rx_personalized_marker) && Intrinsics.e(this.restaurant_description, restaurantInfo.restaurant_description) && Intrinsics.e(this.help_card, restaurantInfo.help_card) && Intrinsics.e(this.constraints, restaurantInfo.constraints) && this.enable_menuv2_bulk_edit_quantity == restaurantInfo.enable_menuv2_bulk_edit_quantity && Intrinsics.e(this.restaurant_offer_presentation_info, restaurantInfo.restaurant_offer_presentation_info) && this.has_kidscategory_items == restaurantInfo.has_kidscategory_items && Intrinsics.e(this.train_order_details, restaurantInfo.train_order_details) && Intrinsics.e(this.external_ratings, restaurantInfo.external_ratings) && Intrinsics.e(this.ratings_display_preference, restaurantInfo.ratings_display_preference) && Intrinsics.e(this.background_image_overlay_info, restaurantInfo.background_image_overlay_info) && Intrinsics.e(this.pocket_hero_menu_dropdown, restaurantInfo.pocket_hero_menu_dropdown) && Intrinsics.e(this.pocket_hero_tool_tip, restaurantInfo.pocket_hero_tool_tip) && Intrinsics.e(this.offer_comms_style, restaurantInfo.offer_comms_style) && Intrinsics.e(this.menu_page_display_type, restaurantInfo.menu_page_display_type) && Intrinsics.e(this.pocket_hero_menu_popup, restaurantInfo.pocket_hero_menu_popup) && Intrinsics.e(this.pocket_hero_cart_type, restaurantInfo.pocket_hero_cart_type) && Intrinsics.e(this.menu_header_lottie, restaurantInfo.menu_header_lottie) && Intrinsics.e(this.featured_section_info, restaurantInfo.featured_section_info) && Intrinsics.e(this.campaign_id, restaurantInfo.campaign_id) && this.disable_search == restaurantInfo.disable_search && this.hide_group_order == restaurantInfo.hide_group_order && this.hide_additional_options == restaurantInfo.hide_additional_options && Intrinsics.e(this.request_contexts, restaurantInfo.request_contexts) && this.has_bolt_items == restaurantInfo.has_bolt_items && this.has_static_info == restaurantInfo.has_static_info && Intrinsics.e(this.static_info, restaurantInfo.static_info) && Intrinsics.e(this.dish_style, restaurantInfo.dish_style) && Intrinsics.e(this.menu_scroll_config, restaurantInfo.menu_scroll_config) && Intrinsics.e(this.ratings_presentation_config, restaurantInfo.ratings_presentation_config) && this.show_eo_offer == restaurantInfo.show_eo_offer && Intrinsics.e(this.restaurant_footer_info, restaurantInfo.restaurant_footer_info) && Intrinsics.e(this.price_comparison_comms, restaurantInfo.price_comparison_comms) && Intrinsics.e(this.widget_badges, restaurantInfo.widget_badges) && this.enable_widget_badges == restaurantInfo.enable_widget_badges && this.hide_ratings == restaurantInfo.hide_ratings && Intrinsics.e(this.timings_info, restaurantInfo.timings_info) && Intrinsics.e(this.phone, restaurantInfo.phone) && Intrinsics.e(this.postal_code, restaurantInfo.postal_code) && Intrinsics.e(this.state, restaurantInfo.state) && Intrinsics.e(this.pre_nudge_banners, restaurantInfo.pre_nudge_banners) && Intrinsics.e(this.dynamic_sla, restaurantInfo.dynamic_sla) && this.hide_cuisines == restaurantInfo.hide_cuisines;
    }

    public final Accessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final String getAd_tracking_id() {
        return this.ad_tracking_id;
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    public final AggregatedDiscountInfo getAggregated_discount_info() {
        return this.aggregated_discount_info;
    }

    public final AggregatedDiscountInfo getAggregated_discount_info_v2() {
        return this.aggregated_discount_info_v2;
    }

    public final AggregatedDiscountInfoV3 getAggregated_discount_info_v3() {
        return this.aggregated_discount_info_v3;
    }

    public final AggregatedDiscountInfoV4 getAggregated_discount_info_v4() {
        return this.aggregated_discount_info_v4;
    }

    @NotNull
    public final String getAlt_text() {
        return this.alt_text;
    }

    @NotNull
    public final String getArea_name() {
        return this.area_name;
    }

    @NotNull
    public final String getArea_postal_code() {
        return this.area_postal_code;
    }

    @NotNull
    public final List<RestAttributes> getAttributes() {
        return this.attributes;
    }

    public final RestaurantAvailability getAvailability() {
        return this.availability;
    }

    @NotNull
    public final String getAvailability_serviceability_message() {
        return this.availability_serviceability_message;
    }

    public final float getAvg_rating() {
        return this.avg_rating;
    }

    @NotNull
    public final String getAvg_rating_string() {
        return this.avg_rating_string;
    }

    @NotNull
    public final String getBackground_image() {
        return this.background_image;
    }

    public final BackgroundImageOverlayInfo getBackground_image_overlay_info() {
        return this.background_image_overlay_info;
    }

    public final RestaurantBadges getBadges() {
        return this.badges;
    }

    public final BadgesEntityResponse getBadges_v2() {
        return this.badges_v2;
    }

    @NotNull
    public final String getBrand_header_text() {
        return this.brand_header_text;
    }

    public final BrandPages getBrand_pages() {
        return this.brand_pages;
    }

    @NotNull
    public final String getCampaign_id() {
        return this.campaign_id;
    }

    public final DiscoverCartOrderabilityResponse getCart_orderability_nudge_banner() {
        return this.cart_orderability_nudge_banner;
    }

    @NotNull
    public final String getCity() {
        return this.city;
    }

    @NotNull
    public final String getCloudinary_image_id() {
        return this.cloudinary_image_id;
    }

    public final CategoryOrderValueConstraints getConstraints() {
        return this.constraints;
    }

    @NotNull
    public final String getCost_for_two() {
        return this.cost_for_two;
    }

    @NotNull
    public final String getCost_for_two_message() {
        return this.cost_for_two_message;
    }

    @NotNull
    public final List<CreatorContent> getCreator_contents() {
        return this.creator_contents;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<String> getCuisines() {
        return this.cuisines;
    }

    public final AdsUI getDifferentiated_ui() {
        return this.differentiated_ui;
    }

    public final boolean getDisable_search() {
        return this.disable_search;
    }

    public final DisabledInfo getDisabled_info() {
        return this.disabled_info;
    }

    public final DishStyle getDish_style() {
        return this.dish_style;
    }

    @NotNull
    public final RestaurantDisplayType getDisplay_type() {
        return this.display_type;
    }

    public final DynamicSla getDynamic_sla() {
        return this.dynamic_sla;
    }

    public final boolean getEnable_menuv2_bulk_edit_quantity() {
        return this.enable_menuv2_bulk_edit_quantity;
    }

    public final boolean getEnable_widget_badges() {
        return this.enable_widget_badges;
    }

    @NotNull
    public final List<ExpectationNotifier> getExpectation_notifiers() {
        return this.expectation_notifiers;
    }

    public final ExternalRatings getExternal_ratings() {
        return this.external_ratings;
    }

    @NotNull
    public final String getFavorite() {
        return this.favorite;
    }

    public final boolean getFavourite() {
        return this.favourite;
    }

    public final FeaturedSectionInfo getFeatured_section_info() {
        return this.featured_section_info;
    }

    public final FeeDetails getFee_details() {
        return this.fee_details;
    }

    @NotNull
    public final String getFull_address() {
        return this.full_address;
    }

    @NotNull
    public final List<GeneralPurposeInfo> getGeneral_purpose_info_list() {
        return this.general_purpose_info_list;
    }

    @NotNull
    public final List<GeneralPurposeOuterInfo> getGeneral_purpose_info_list_v2() {
        return this.general_purpose_info_list_v2;
    }

    public final boolean getHas_bestseller_items() {
        return this.has_bestseller_items;
    }

    public final boolean getHas_bolt_items() {
        return this.has_bolt_items;
    }

    public final boolean getHas_guiltfree_items() {
        return this.has_guiltfree_items;
    }

    public final boolean getHas_healthy_items() {
        return this.has_healthy_items;
    }

    public final boolean getHas_kidscategory_items() {
        return this.has_kidscategory_items;
    }

    public final boolean getHas_static_info() {
        return this.has_static_info;
    }

    public final boolean getHas_surge() {
        return this.has_surge;
    }

    public final HeaderBanner getHeader_banner() {
        return this.header_banner;
    }

    public final HelpCard getHelp_card() {
        return this.help_card;
    }

    public final boolean getHide_additional_options() {
        return this.hide_additional_options;
    }

    public final boolean getHide_cuisines() {
        return this.hide_cuisines;
    }

    public final boolean getHide_group_order() {
        return this.hide_group_order;
    }

    public final boolean getHide_ratings() {
        return this.hide_ratings;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final Map<String, ItemNudge> getItem_nudges() {
        return this.item_nudges;
    }

    @NotNull
    public final List<RestaurantLabel> getLabels() {
        return this.labels;
    }

    @NotNull
    public final String getLat_long() {
        return this.lat_long;
    }

    @NotNull
    public final String getLocality() {
        return this.locality;
    }

    @NotNull
    public final String getLogo() {
        return this.logo;
    }

    public final LoyaltyDiscoverPresentationInfo getLoyalty_discover_presentation_info() {
        return this.loyalty_discover_presentation_info;
    }

    @NotNull
    public final List<MediaDetails> getMedia_details() {
        return this.media_details;
    }

    public final MenuHeaderLottie getMenu_header_lottie() {
        return this.menu_header_lottie;
    }

    @NotNull
    public final MenuPageDisplayType getMenu_page_display_type() {
        return this.menu_page_display_type;
    }

    public final MenuScrollConfig getMenu_scroll_config() {
        return this.menu_scroll_config;
    }

    public final boolean getMulti_outlet() {
        return this.multi_outlet;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final NearestOutletNudge getNearest_outlet_nudge() {
        return this.nearest_outlet_nudge;
    }

    @NotNull
    public final String getNew_user_default_string() {
        return this.new_user_default_string;
    }

    @NotNull
    public final List<NudgeBanner> getNudge_banners() {
        return this.nudge_banners;
    }

    @NotNull
    public final Map<String, OfferCommsStyle> getOffer_comms_style() {
        return this.offer_comms_style;
    }

    public final OrderabilityCommunication getOrderability_communication() {
        return this.orderability_communication;
    }

    public final long getParent_id() {
        return this.parent_id;
    }

    @NotNull
    public final String getPhone() {
        return this.phone;
    }

    @NotNull
    public final String getPocket_hero_cart_type() {
        return this.pocket_hero_cart_type;
    }

    public final PocketHeroMenuHeaderDropDown getPocket_hero_menu_dropdown() {
        return this.pocket_hero_menu_dropdown;
    }

    public final PocketHeroMenuHeaderPopUp getPocket_hero_menu_popup() {
        return this.pocket_hero_menu_popup;
    }

    public final PocketHeroToolTip getPocket_hero_tool_tip() {
        return this.pocket_hero_tool_tip;
    }

    @NotNull
    public final String getPostal_code() {
        return this.postal_code;
    }

    @NotNull
    public final List<PreNudgeBanner> getPre_nudge_banners() {
        return this.pre_nudge_banners;
    }

    public final PreOrderSlot getPre_order_slot() {
        return this.pre_order_slot;
    }

    public final PriceComparisonComms getPrice_comparison_comms() {
        return this.price_comparison_comms;
    }

    public final boolean getPromoted() {
        return this.promoted;
    }

    @NotNull
    public final List<RatingDisposition> getRating_disposition_list() {
        return this.rating_disposition_list;
    }

    @NotNull
    public final RatingSlab getRating_slab() {
        return this.rating_slab;
    }

    @NotNull
    public final RatingsDisplayPreference getRatings_display_preference() {
        return this.ratings_display_preference;
    }

    public final RatingsPresentationConfig getRatings_presentation_config() {
        return this.ratings_presentation_config;
    }

    public final Cta getRead_reviews_cta() {
        return this.read_reviews_cta;
    }

    @NotNull
    public final List<String> getRequest_contexts() {
        return this.request_contexts;
    }

    @NotNull
    public final RestaurantCategory getRestaurant_category() {
        return this.restaurant_category;
    }

    @NotNull
    public final String getRestaurant_description() {
        return this.restaurant_description;
    }

    public final RestaurantFooterInfo getRestaurant_footer_info() {
        return this.restaurant_footer_info;
    }

    public final RestaurantOfferPresentationInfo getRestaurant_offer_presentation_info() {
        return this.restaurant_offer_presentation_info;
    }

    public final ReviewsSummary getReviews_summary() {
        return this.reviews_summary;
    }

    @NotNull
    public final List<Ribbon> getRibbon() {
        return this.ribbon;
    }

    public final RxPersonalizedMarker getRx_personalized_marker() {
        return this.rx_personalized_marker;
    }

    public final boolean getSelect() {
        return this.select;
    }

    public final ShowAllOutlet getShow_all_outlet() {
        return this.show_all_outlet;
    }

    public final boolean getShow_eo_offer() {
        return this.show_eo_offer;
    }

    @NotNull
    public final String getSimilar_restaurant_available() {
        return this.similar_restaurant_available;
    }

    public final RestaurantSla getSla() {
        return this.sla;
    }

    public final boolean getSld() {
        return this.sld;
    }

    @NotNull
    public final String getSlug_string() {
        return this.slug_string;
    }

    public final RestaurantSlugs getSlugs() {
        return this.slugs;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    public final StaticRestaurantInfo getStatic_info() {
        return this.static_info;
    }

    public final RestaurantTakeawayInfo getTakeaway_info() {
        return this.takeaway_info;
    }

    public final boolean getThird_party_address() {
        return this.third_party_address;
    }

    @NotNull
    public final String getThird_party_vendor() {
        return this.third_party_vendor;
    }

    public final TimingsInfo getTimings_info() {
        return this.timings_info;
    }

    public final ToolTip getTool_tip() {
        return this.tool_tip;
    }

    public final int getTotal_ratings() {
        return this.total_ratings;
    }

    @NotNull
    public final String getTotal_ratings_string() {
        return this.total_ratings_string;
    }

    @NotNull
    public final String getTrade_campaign_headers() {
        return this.trade_campaign_headers;
    }

    @NotNull
    public final List<TradeCampaignHeader> getTrade_campaign_headers_v2() {
        return this.trade_campaign_headers_v2;
    }

    public final TrainOrderDetails getTrain_order_details() {
        return this.train_order_details;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getUnique_id() {
        return this.unique_id;
    }

    @NotNull
    public final String getUnorderable_message() {
        return this.unorderable_message;
    }

    public final UserLastRatingDetails getUser_last_rating_details() {
        return this.user_last_rating_details;
    }

    public final boolean getVeg() {
        return this.veg;
    }

    @NotNull
    public final List<PositionedWidgetBadgeList> getWidget_badges() {
        return this.widget_badges;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.name), 37, this.city);
        RestaurantSlugs restaurantSlugs = this.slugs;
        int iC = defpackage.w.c(defpackage.w.c(androidx.appcompat.widget.a1.c(this.avg_rating, androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iB + (restaurantSlugs != null ? restaurantSlugs.hashCode() : 0)) * 37, 37, this.unique_id), 37, this.cloudinary_image_id), 37, this.address), 37, this.locality), 37, this.area_name), 37, this.cost_for_two), 37, this.cost_for_two_message), 37, this.cuisines), 37), 37, this.veg), 37, this.favourite);
        FeeDetails feeDetails = this.fee_details;
        int iB2 = defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.c((iC + (feeDetails != null ? feeDetails.hashCode() : 0)) * 37, 37, this.parent_id), 37, this.avg_rating_string), 37, this.total_ratings_string), 37, this.promoted), 37, this.ad_tracking_id);
        RestaurantSla restaurantSla = this.sla;
        int iHashCode = (iB2 + (restaurantSla != null ? restaurantSla.hashCode() : 0)) * 37;
        RestaurantAvailability restaurantAvailability = this.availability;
        int iHashCode2 = (iHashCode + (restaurantAvailability != null ? restaurantAvailability.hashCode() : 0)) * 37;
        AggregatedDiscountInfo aggregatedDiscountInfo = this.aggregated_discount_info;
        int iHashCode3 = (iHashCode2 + (aggregatedDiscountInfo != null ? aggregatedDiscountInfo.hashCode() : 0)) * 37;
        RestaurantBadges restaurantBadges = this.badges;
        int iC2 = defpackage.w.c(defpackage.w.c((iHashCode3 + (restaurantBadges != null ? restaurantBadges.hashCode() : 0)) * 37, 37, this.select), 37, this.sld);
        ToolTip toolTip = this.tool_tip;
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.d((iC2 + (toolTip != null ? toolTip.hashCode() : 0)) * 37, 37, this.ribbon), 37, this.slug_string), 37, this.multi_outlet), 37, this.third_party_address), 37, this.third_party_vendor), 37, this.new_user_default_string), 37, this.rating_disposition_list);
        UserLastRatingDetails userLastRatingDetails = this.user_last_rating_details;
        int iC3 = defpackage.w.c((iD + (userLastRatingDetails != null ? userLastRatingDetails.hashCode() : 0)) * 37, 37, this.is_preorderable);
        PreOrderSlot preOrderSlot = this.pre_order_slot;
        int iC4 = defpackage.w.c(defpackage.w.c((iC3 + (preOrderSlot != null ? preOrderSlot.hashCode() : 0)) * 37, 37, this.is_festive_preorder), 37, this.is_cafe);
        RestaurantTakeawayInfo restaurantTakeawayInfo = this.takeaway_info;
        int iB3 = androidx.camera.camera2.internal.l.b(this.total_ratings, defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.c(defpackage.w.b(defpackage.w.b((iC4 + (restaurantTakeawayInfo != null ? restaurantTakeawayInfo.hashCode() : 0)) * 37, 37, this.unorderable_message), 37, this.full_address), 37, this.is_open), 37, this.labels), 37, this.logo), 37);
        AggregatedDiscountInfo aggregatedDiscountInfo2 = this.aggregated_discount_info_v2;
        int iC5 = defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c((iB3 + (aggregatedDiscountInfo2 != null ? aggregatedDiscountInfo2.hashCode() : 0)) * 37, 37, this.has_surge), 37, this.type), 37, this.favorite), 37, this.similar_restaurant_available), 37, this.trade_campaign_headers), 37, this.nudge_banners), 37, this.is_slot_invalid);
        HeaderBanner headerBanner = this.header_banner;
        int iD2 = androidx.activity.a.d(this.item_nudges, androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iC5 + (headerBanner != null ? headerBanner.hashCode() : 0)) * 37, 37, this.general_purpose_info_list), 37, this.expectation_notifiers), 37, this.trade_campaign_headers_v2), 37, this.general_purpose_info_list_v2), 37);
        BadgesEntityResponse badgesEntityResponse = this.badges_v2;
        int iB4 = defpackage.w.b((iD2 + (badgesEntityResponse != null ? badgesEntityResponse.hashCode() : 0)) * 37, 37, this.alt_text);
        Accessibility accessibility = this.accessibility;
        int iHashCode4 = (iB4 + (accessibility != null ? accessibility.hashCode() : 0)) * 37;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = this.aggregated_discount_info_v3;
        int iHashCode5 = (iHashCode4 + (aggregatedDiscountInfoV3 != null ? aggregatedDiscountInfoV3.hashCode() : 0)) * 37;
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = this.loyalty_discover_presentation_info;
        int iB5 = defpackage.w.b((this.restaurant_category.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.b((this.rating_slab.hashCode() + ((iHashCode5 + (loyaltyDiscoverPresentationInfo != null ? loyaltyDiscoverPresentationInfo.hashCode() : 0)) * 37)) * 37, 37, this.availability_serviceability_message), 37, this.attributes), 37, this.has_healthy_items)) * 37, 37, this.background_image);
        OrderabilityCommunication orderabilityCommunication = this.orderability_communication;
        int iB6 = defpackage.w.b(defpackage.w.c(defpackage.w.c(defpackage.w.c((iB5 + (orderabilityCommunication != null ? orderabilityCommunication.hashCode() : 0)) * 37, 37, this.has_bestseller_items), 37, this.has_guiltfree_items), 37, this.is_guiltfree_brand), 37, this.brand_header_text);
        BrandPages brandPages = this.brand_pages;
        int iHashCode6 = (iB6 + (brandPages != null ? brandPages.hashCode() : 0)) * 37;
        NearestOutletNudge nearestOutletNudge = this.nearest_outlet_nudge;
        int iHashCode7 = (iHashCode6 + (nearestOutletNudge != null ? nearestOutletNudge.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode8 = (iHashCode7 + (cta != null ? cta.hashCode() : 0)) * 37;
        DisabledInfo disabledInfo = this.disabled_info;
        int iHashCode9 = (iHashCode8 + (disabledInfo != null ? disabledInfo.hashCode() : 0)) * 37;
        Cta cta2 = this.read_reviews_cta;
        int iHashCode10 = (iHashCode9 + (cta2 != null ? cta2.hashCode() : 0)) * 37;
        AdsUI adsUI = this.differentiated_ui;
        int iHashCode11 = (iHashCode10 + (adsUI != null ? adsUI.hashCode() : 0)) * 37;
        ReviewsSummary reviewsSummary = this.reviews_summary;
        int iHashCode12 = (iHashCode11 + (reviewsSummary != null ? reviewsSummary.hashCode() : 0)) * 37;
        DiscoverCartOrderabilityResponse discoverCartOrderabilityResponse = this.cart_orderability_nudge_banner;
        int iD3 = androidx.camera.camera2.internal.l.d((this.display_type.hashCode() + ((iHashCode12 + (discoverCartOrderabilityResponse != null ? discoverCartOrderabilityResponse.hashCode() : 0)) * 37)) * 37, 37, this.media_details);
        ShowAllOutlet showAllOutlet = this.show_all_outlet;
        int iD4 = androidx.camera.camera2.internal.l.d(defpackage.w.c((iD3 + (showAllOutlet != null ? showAllOutlet.hashCode() : 0)) * 37, 37, this.is_newly_onboarded), 37, this.creator_contents);
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = this.aggregated_discount_info_v4;
        int iB7 = defpackage.w.b(defpackage.w.b((iD4 + (aggregatedDiscountInfoV4 != null ? aggregatedDiscountInfoV4.hashCode() : 0)) * 37, 37, this.area_postal_code), 37, this.lat_long);
        RxPersonalizedMarker rxPersonalizedMarker = this.rx_personalized_marker;
        int iB8 = defpackage.w.b((iB7 + (rxPersonalizedMarker != null ? rxPersonalizedMarker.hashCode() : 0)) * 37, 37, this.restaurant_description);
        HelpCard helpCard = this.help_card;
        int iHashCode13 = (iB8 + (helpCard != null ? helpCard.hashCode() : 0)) * 37;
        CategoryOrderValueConstraints categoryOrderValueConstraints = this.constraints;
        int iC6 = defpackage.w.c((iHashCode13 + (categoryOrderValueConstraints != null ? categoryOrderValueConstraints.hashCode() : 0)) * 37, 37, this.enable_menuv2_bulk_edit_quantity);
        RestaurantOfferPresentationInfo restaurantOfferPresentationInfo = this.restaurant_offer_presentation_info;
        int iC7 = defpackage.w.c((iC6 + (restaurantOfferPresentationInfo != null ? restaurantOfferPresentationInfo.hashCode() : 0)) * 37, 37, this.has_kidscategory_items);
        TrainOrderDetails trainOrderDetails = this.train_order_details;
        int iHashCode14 = (iC7 + (trainOrderDetails != null ? trainOrderDetails.hashCode() : 0)) * 37;
        ExternalRatings externalRatings = this.external_ratings;
        int iHashCode15 = (this.ratings_display_preference.hashCode() + ((iHashCode14 + (externalRatings != null ? externalRatings.hashCode() : 0)) * 37)) * 37;
        BackgroundImageOverlayInfo backgroundImageOverlayInfo = this.background_image_overlay_info;
        int iHashCode16 = (iHashCode15 + (backgroundImageOverlayInfo != null ? backgroundImageOverlayInfo.hashCode() : 0)) * 37;
        PocketHeroMenuHeaderDropDown pocketHeroMenuHeaderDropDown = this.pocket_hero_menu_dropdown;
        int iHashCode17 = (iHashCode16 + (pocketHeroMenuHeaderDropDown != null ? pocketHeroMenuHeaderDropDown.hashCode() : 0)) * 37;
        PocketHeroToolTip pocketHeroToolTip = this.pocket_hero_tool_tip;
        int iHashCode18 = (this.menu_page_display_type.hashCode() + androidx.activity.a.d(this.offer_comms_style, (iHashCode17 + (pocketHeroToolTip != null ? pocketHeroToolTip.hashCode() : 0)) * 37, 37)) * 37;
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = this.pocket_hero_menu_popup;
        int iB9 = defpackage.w.b((iHashCode18 + (pocketHeroMenuHeaderPopUp != null ? pocketHeroMenuHeaderPopUp.hashCode() : 0)) * 37, 37, this.pocket_hero_cart_type);
        MenuHeaderLottie menuHeaderLottie = this.menu_header_lottie;
        int iHashCode19 = (iB9 + (menuHeaderLottie != null ? menuHeaderLottie.hashCode() : 0)) * 37;
        FeaturedSectionInfo featuredSectionInfo = this.featured_section_info;
        int iC8 = defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.b((iHashCode19 + (featuredSectionInfo != null ? featuredSectionInfo.hashCode() : 0)) * 37, 37, this.campaign_id), 37, this.disable_search), 37, this.hide_group_order), 37, this.hide_additional_options), 37, this.request_contexts), 37, this.has_bolt_items), 37, this.has_static_info);
        StaticRestaurantInfo staticRestaurantInfo = this.static_info;
        int iHashCode20 = (iC8 + (staticRestaurantInfo != null ? staticRestaurantInfo.hashCode() : 0)) * 37;
        DishStyle dishStyle = this.dish_style;
        int iHashCode21 = (iHashCode20 + (dishStyle != null ? dishStyle.hashCode() : 0)) * 37;
        MenuScrollConfig menuScrollConfig = this.menu_scroll_config;
        int iHashCode22 = (iHashCode21 + (menuScrollConfig != null ? menuScrollConfig.hashCode() : 0)) * 37;
        RatingsPresentationConfig ratingsPresentationConfig = this.ratings_presentation_config;
        int iC9 = defpackage.w.c((iHashCode22 + (ratingsPresentationConfig != null ? ratingsPresentationConfig.hashCode() : 0)) * 37, 37, this.show_eo_offer);
        RestaurantFooterInfo restaurantFooterInfo = this.restaurant_footer_info;
        int iHashCode23 = (iC9 + (restaurantFooterInfo != null ? restaurantFooterInfo.hashCode() : 0)) * 37;
        PriceComparisonComms priceComparisonComms = this.price_comparison_comms;
        int iC10 = defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.d((iHashCode23 + (priceComparisonComms != null ? priceComparisonComms.hashCode() : 0)) * 37, 37, this.widget_badges), 37, this.enable_widget_badges), 37, this.hide_ratings);
        TimingsInfo timingsInfo = this.timings_info;
        int iD5 = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b((iC10 + (timingsInfo != null ? timingsInfo.hashCode() : 0)) * 37, 37, this.phone), 37, this.postal_code), 37, this.state), 37, this.pre_nudge_banners);
        DynamicSla dynamicSla = this.dynamic_sla;
        int iHashCode24 = Boolean.hashCode(this.hide_cuisines) + ((iD5 + (dynamicSla != null ? dynamicSla.hashCode() : 0)) * 37);
        this.hashCode = iHashCode24;
        return iHashCode24;
    }

    /* JADX INFO: renamed from: is_cafe, reason: from getter */
    public final boolean getIs_cafe() {
        return this.is_cafe;
    }

    /* JADX INFO: renamed from: is_festive_preorder, reason: from getter */
    public final boolean getIs_festive_preorder() {
        return this.is_festive_preorder;
    }

    /* JADX INFO: renamed from: is_guiltfree_brand, reason: from getter */
    public final boolean getIs_guiltfree_brand() {
        return this.is_guiltfree_brand;
    }

    /* JADX INFO: renamed from: is_newly_onboarded, reason: from getter */
    public final boolean getIs_newly_onboarded() {
        return this.is_newly_onboarded;
    }

    /* JADX INFO: renamed from: is_open, reason: from getter */
    public final boolean getIs_open() {
        return this.is_open;
    }

    /* JADX INFO: renamed from: is_preorderable, reason: from getter */
    public final boolean getIs_preorderable() {
        return this.is_preorderable;
    }

    /* JADX INFO: renamed from: is_slot_invalid, reason: from getter */
    public final boolean getIs_slot_invalid() {
        return this.is_slot_invalid;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.v("city=", Internal.sanitize(this.city), arrayList);
        RestaurantSlugs restaurantSlugs = this.slugs;
        if (restaurantSlugs != null) {
            arrayList.add("slugs=" + restaurantSlugs);
        }
        com.google.android.gms.internal.ads.a.v("unique_id=", Internal.sanitize(this.unique_id), arrayList);
        com.google.android.gms.internal.ads.a.v("cloudinary_image_id=", Internal.sanitize(this.cloudinary_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("address=", Internal.sanitize(this.address), arrayList);
        com.google.android.gms.internal.ads.a.v("locality=", Internal.sanitize(this.locality), arrayList);
        com.google.android.gms.internal.ads.a.v("area_name=", Internal.sanitize(this.area_name), arrayList);
        com.google.android.gms.internal.ads.a.v("cost_for_two=", Internal.sanitize(this.cost_for_two), arrayList);
        com.google.android.gms.internal.ads.a.v("cost_for_two_message=", Internal.sanitize(this.cost_for_two_message), arrayList);
        if (!this.cuisines.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("cuisines=", Internal.sanitize(this.cuisines), arrayList);
        }
        com.google.android.gms.internal.ads.a.p("avg_rating=", this.avg_rating, arrayList);
        com.appsflyer.internal.k.y("veg=", arrayList, this.veg);
        com.appsflyer.internal.k.y("favourite=", arrayList, this.favourite);
        FeeDetails feeDetails = this.fee_details;
        if (feeDetails != null) {
            arrayList.add("fee_details=" + feeDetails);
        }
        com.google.android.gms.internal.ads.a.o(this.parent_id, "parent_id=", arrayList);
        com.google.android.gms.internal.ads.a.v("avg_rating_string=", Internal.sanitize(this.avg_rating_string), arrayList);
        com.google.android.gms.internal.ads.a.v("total_ratings_string=", Internal.sanitize(this.total_ratings_string), arrayList);
        com.appsflyer.internal.k.y("promoted=", arrayList, this.promoted);
        com.google.android.gms.internal.ads.a.v("ad_tracking_id=", Internal.sanitize(this.ad_tracking_id), arrayList);
        RestaurantSla restaurantSla = this.sla;
        if (restaurantSla != null) {
            arrayList.add("sla=" + restaurantSla);
        }
        RestaurantAvailability restaurantAvailability = this.availability;
        if (restaurantAvailability != null) {
            arrayList.add("availability=" + restaurantAvailability);
        }
        AggregatedDiscountInfo aggregatedDiscountInfo = this.aggregated_discount_info;
        if (aggregatedDiscountInfo != null) {
            arrayList.add("aggregated_discount_info=" + aggregatedDiscountInfo);
        }
        RestaurantBadges restaurantBadges = this.badges;
        if (restaurantBadges != null) {
            arrayList.add("badges=" + restaurantBadges);
        }
        com.appsflyer.internal.k.y("select=", arrayList, this.select);
        com.appsflyer.internal.k.y("sld=", arrayList, this.sld);
        ToolTip toolTip = this.tool_tip;
        if (toolTip != null) {
            arrayList.add("tool_tip=" + toolTip);
        }
        if (!this.ribbon.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("ribbon=", arrayList, this.ribbon);
        }
        com.google.android.gms.internal.ads.a.v("slug_string=", Internal.sanitize(this.slug_string), arrayList);
        com.appsflyer.internal.k.y("multi_outlet=", arrayList, this.multi_outlet);
        com.appsflyer.internal.k.y("third_party_address=", arrayList, this.third_party_address);
        com.google.android.gms.internal.ads.a.v("third_party_vendor=", Internal.sanitize(this.third_party_vendor), arrayList);
        com.google.android.gms.internal.ads.a.v("new_user_default_string=", Internal.sanitize(this.new_user_default_string), arrayList);
        if (!this.rating_disposition_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("rating_disposition_list=", arrayList, this.rating_disposition_list);
        }
        UserLastRatingDetails userLastRatingDetails = this.user_last_rating_details;
        if (userLastRatingDetails != null) {
            arrayList.add("user_last_rating_details=" + userLastRatingDetails);
        }
        com.appsflyer.internal.k.y("is_preorderable=", arrayList, this.is_preorderable);
        PreOrderSlot preOrderSlot = this.pre_order_slot;
        if (preOrderSlot != null) {
            arrayList.add("pre_order_slot=" + preOrderSlot);
        }
        com.appsflyer.internal.k.y("is_festive_preorder=", arrayList, this.is_festive_preorder);
        com.appsflyer.internal.k.y("is_cafe=", arrayList, this.is_cafe);
        RestaurantTakeawayInfo restaurantTakeawayInfo = this.takeaway_info;
        if (restaurantTakeawayInfo != null) {
            arrayList.add("takeaway_info=" + restaurantTakeawayInfo);
        }
        com.google.android.gms.internal.ads.a.v("unorderable_message=", Internal.sanitize(this.unorderable_message), arrayList);
        com.google.android.gms.internal.ads.a.v("full_address=", Internal.sanitize(this.full_address), arrayList);
        com.appsflyer.internal.k.y("is_open=", arrayList, this.is_open);
        if (!this.labels.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("labels=", arrayList, this.labels);
        }
        com.google.android.gms.internal.ads.a.v("logo=", Internal.sanitize(this.logo), arrayList);
        com.appsflyer.internal.k.q(this.total_ratings, "total_ratings=", arrayList);
        AggregatedDiscountInfo aggregatedDiscountInfo2 = this.aggregated_discount_info_v2;
        if (aggregatedDiscountInfo2 != null) {
            arrayList.add("aggregated_discount_info_v2=" + aggregatedDiscountInfo2);
        }
        com.appsflyer.internal.k.y("has_surge=", arrayList, this.has_surge);
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("favorite=", Internal.sanitize(this.favorite), arrayList);
        com.google.android.gms.internal.ads.a.v("similar_restaurant_available=", Internal.sanitize(this.similar_restaurant_available), arrayList);
        com.google.android.gms.internal.ads.a.v("trade_campaign_headers=", Internal.sanitize(this.trade_campaign_headers), arrayList);
        if (!this.nudge_banners.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("nudge_banners=", arrayList, this.nudge_banners);
        }
        com.appsflyer.internal.k.y("is_slot_invalid=", arrayList, this.is_slot_invalid);
        HeaderBanner headerBanner = this.header_banner;
        if (headerBanner != null) {
            arrayList.add("header_banner=" + headerBanner);
        }
        if (!this.general_purpose_info_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("general_purpose_info_list=", arrayList, this.general_purpose_info_list);
        }
        if (!this.expectation_notifiers.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("expectation_notifiers=", arrayList, this.expectation_notifiers);
        }
        if (!this.trade_campaign_headers_v2.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("trade_campaign_headers_v2=", arrayList, this.trade_campaign_headers_v2);
        }
        if (!this.general_purpose_info_list_v2.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("general_purpose_info_list_v2=", arrayList, this.general_purpose_info_list_v2);
        }
        if (!this.item_nudges.isEmpty()) {
            com.swiggy.assure.v1.x0.A("item_nudges=", this.item_nudges, arrayList);
        }
        BadgesEntityResponse badgesEntityResponse = this.badges_v2;
        if (badgesEntityResponse != null) {
            arrayList.add("badges_v2=" + badgesEntityResponse);
        }
        com.google.android.gms.internal.ads.a.v("alt_text=", Internal.sanitize(this.alt_text), arrayList);
        Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            arrayList.add("accessibility=" + accessibility);
        }
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = this.aggregated_discount_info_v3;
        if (aggregatedDiscountInfoV3 != null) {
            arrayList.add("aggregated_discount_info_v3=" + aggregatedDiscountInfoV3);
        }
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = this.loyalty_discover_presentation_info;
        if (loyaltyDiscoverPresentationInfo != null) {
            arrayList.add("loyalty_discover_presentation_info=" + loyaltyDiscoverPresentationInfo);
        }
        arrayList.add("rating_slab=" + this.rating_slab);
        com.google.android.gms.internal.ads.a.v("availability_serviceability_message=", Internal.sanitize(this.availability_serviceability_message), arrayList);
        if (!this.attributes.isEmpty()) {
            com.google.android.gms.internal.ads.a.w(Constants.SessionReplay.URL_ATTRIBUTES_PARAM, arrayList, this.attributes);
        }
        com.appsflyer.internal.k.y("has_healthy_items=", arrayList, this.has_healthy_items);
        arrayList.add("restaurant_category=" + this.restaurant_category);
        com.google.android.gms.internal.ads.a.v("background_image=", Internal.sanitize(this.background_image), arrayList);
        OrderabilityCommunication orderabilityCommunication = this.orderability_communication;
        if (orderabilityCommunication != null) {
            arrayList.add("orderability_communication=" + orderabilityCommunication);
        }
        com.appsflyer.internal.k.y("has_bestseller_items=", arrayList, this.has_bestseller_items);
        com.appsflyer.internal.k.y("has_guiltfree_items=", arrayList, this.has_guiltfree_items);
        com.appsflyer.internal.k.y("is_guiltfree_brand=", arrayList, this.is_guiltfree_brand);
        com.google.android.gms.internal.ads.a.v("brand_header_text=", Internal.sanitize(this.brand_header_text), arrayList);
        BrandPages brandPages = this.brand_pages;
        if (brandPages != null) {
            arrayList.add("brand_pages=" + brandPages);
        }
        NearestOutletNudge nearestOutletNudge = this.nearest_outlet_nudge;
        if (nearestOutletNudge != null) {
            arrayList.add("nearest_outlet_nudge=" + nearestOutletNudge);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        DisabledInfo disabledInfo = this.disabled_info;
        if (disabledInfo != null) {
            arrayList.add("disabled_info=" + disabledInfo);
        }
        Cta cta2 = this.read_reviews_cta;
        if (cta2 != null) {
            com.appsflyer.internal.k.u("read_reviews_cta=", cta2, arrayList);
        }
        AdsUI adsUI = this.differentiated_ui;
        if (adsUI != null) {
            arrayList.add("differentiated_ui=" + adsUI);
        }
        ReviewsSummary reviewsSummary = this.reviews_summary;
        if (reviewsSummary != null) {
            arrayList.add("reviews_summary=" + reviewsSummary);
        }
        DiscoverCartOrderabilityResponse discoverCartOrderabilityResponse = this.cart_orderability_nudge_banner;
        if (discoverCartOrderabilityResponse != null) {
            arrayList.add("cart_orderability_nudge_banner=" + discoverCartOrderabilityResponse);
        }
        arrayList.add("display_type=" + this.display_type);
        if (!this.media_details.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("media_details=", arrayList, this.media_details);
        }
        ShowAllOutlet showAllOutlet = this.show_all_outlet;
        if (showAllOutlet != null) {
            arrayList.add("show_all_outlet=" + showAllOutlet);
        }
        com.appsflyer.internal.k.y("is_newly_onboarded=", arrayList, this.is_newly_onboarded);
        if (!this.creator_contents.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("creator_contents=", arrayList, this.creator_contents);
        }
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = this.aggregated_discount_info_v4;
        if (aggregatedDiscountInfoV4 != null) {
            arrayList.add("aggregated_discount_info_v4=" + aggregatedDiscountInfoV4);
        }
        com.google.android.gms.internal.ads.a.v("area_postal_code=", Internal.sanitize(this.area_postal_code), arrayList);
        com.google.android.gms.internal.ads.a.v("lat_long=", Internal.sanitize(this.lat_long), arrayList);
        RxPersonalizedMarker rxPersonalizedMarker = this.rx_personalized_marker;
        if (rxPersonalizedMarker != null) {
            arrayList.add("rx_personalized_marker=" + rxPersonalizedMarker);
        }
        com.google.android.gms.internal.ads.a.v("restaurant_description=", Internal.sanitize(this.restaurant_description), arrayList);
        HelpCard helpCard = this.help_card;
        if (helpCard != null) {
            arrayList.add("help_card=" + helpCard);
        }
        CategoryOrderValueConstraints categoryOrderValueConstraints = this.constraints;
        if (categoryOrderValueConstraints != null) {
            arrayList.add("constraints=" + categoryOrderValueConstraints);
        }
        com.appsflyer.internal.k.y("enable_menuv2_bulk_edit_quantity=", arrayList, this.enable_menuv2_bulk_edit_quantity);
        RestaurantOfferPresentationInfo restaurantOfferPresentationInfo = this.restaurant_offer_presentation_info;
        if (restaurantOfferPresentationInfo != null) {
            arrayList.add("restaurant_offer_presentation_info=" + restaurantOfferPresentationInfo);
        }
        com.appsflyer.internal.k.y("has_kidscategory_items=", arrayList, this.has_kidscategory_items);
        TrainOrderDetails trainOrderDetails = this.train_order_details;
        if (trainOrderDetails != null) {
            arrayList.add("train_order_details=" + trainOrderDetails);
        }
        ExternalRatings externalRatings = this.external_ratings;
        if (externalRatings != null) {
            arrayList.add("external_ratings=" + externalRatings);
        }
        arrayList.add("ratings_display_preference=" + this.ratings_display_preference);
        BackgroundImageOverlayInfo backgroundImageOverlayInfo = this.background_image_overlay_info;
        if (backgroundImageOverlayInfo != null) {
            arrayList.add("background_image_overlay_info=" + backgroundImageOverlayInfo);
        }
        PocketHeroMenuHeaderDropDown pocketHeroMenuHeaderDropDown = this.pocket_hero_menu_dropdown;
        if (pocketHeroMenuHeaderDropDown != null) {
            arrayList.add("pocket_hero_menu_dropdown=" + pocketHeroMenuHeaderDropDown);
        }
        PocketHeroToolTip pocketHeroToolTip = this.pocket_hero_tool_tip;
        if (pocketHeroToolTip != null) {
            arrayList.add("pocket_hero_tool_tip=" + pocketHeroToolTip);
        }
        if (!this.offer_comms_style.isEmpty()) {
            com.swiggy.assure.v1.x0.A("offer_comms_style=", this.offer_comms_style, arrayList);
        }
        arrayList.add("menu_page_display_type=" + this.menu_page_display_type);
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = this.pocket_hero_menu_popup;
        if (pocketHeroMenuHeaderPopUp != null) {
            arrayList.add("pocket_hero_menu_popup=" + pocketHeroMenuHeaderPopUp);
        }
        com.google.android.gms.internal.ads.a.v("pocket_hero_cart_type=", Internal.sanitize(this.pocket_hero_cart_type), arrayList);
        MenuHeaderLottie menuHeaderLottie = this.menu_header_lottie;
        if (menuHeaderLottie != null) {
            arrayList.add("menu_header_lottie=" + menuHeaderLottie);
        }
        FeaturedSectionInfo featuredSectionInfo = this.featured_section_info;
        if (featuredSectionInfo != null) {
            arrayList.add("featured_section_info=" + featuredSectionInfo);
        }
        com.google.android.gms.internal.ads.a.v("campaign_id=", Internal.sanitize(this.campaign_id), arrayList);
        com.appsflyer.internal.k.y("disable_search=", arrayList, this.disable_search);
        com.appsflyer.internal.k.y("hide_group_order=", arrayList, this.hide_group_order);
        com.appsflyer.internal.k.y("hide_additional_options=", arrayList, this.hide_additional_options);
        if (!this.request_contexts.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("request_contexts=", Internal.sanitize(this.request_contexts), arrayList);
        }
        com.appsflyer.internal.k.y("has_bolt_items=", arrayList, this.has_bolt_items);
        com.appsflyer.internal.k.y("has_static_info=", arrayList, this.has_static_info);
        StaticRestaurantInfo staticRestaurantInfo = this.static_info;
        if (staticRestaurantInfo != null) {
            arrayList.add("static_info=" + staticRestaurantInfo);
        }
        DishStyle dishStyle = this.dish_style;
        if (dishStyle != null) {
            arrayList.add("dish_style=" + dishStyle);
        }
        MenuScrollConfig menuScrollConfig = this.menu_scroll_config;
        if (menuScrollConfig != null) {
            arrayList.add("menu_scroll_config=" + menuScrollConfig);
        }
        RatingsPresentationConfig ratingsPresentationConfig = this.ratings_presentation_config;
        if (ratingsPresentationConfig != null) {
            arrayList.add("ratings_presentation_config=" + ratingsPresentationConfig);
        }
        com.appsflyer.internal.k.y("show_eo_offer=", arrayList, this.show_eo_offer);
        RestaurantFooterInfo restaurantFooterInfo = this.restaurant_footer_info;
        if (restaurantFooterInfo != null) {
            arrayList.add("restaurant_footer_info=" + restaurantFooterInfo);
        }
        PriceComparisonComms priceComparisonComms = this.price_comparison_comms;
        if (priceComparisonComms != null) {
            arrayList.add("price_comparison_comms=" + priceComparisonComms);
        }
        if (!this.widget_badges.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("widget_badges=", arrayList, this.widget_badges);
        }
        com.appsflyer.internal.k.y("enable_widget_badges=", arrayList, this.enable_widget_badges);
        com.appsflyer.internal.k.y("hide_ratings=", arrayList, this.hide_ratings);
        TimingsInfo timingsInfo = this.timings_info;
        if (timingsInfo != null) {
            arrayList.add("timings_info=" + timingsInfo);
        }
        com.google.android.gms.internal.ads.a.v("phone=", Internal.sanitize(this.phone), arrayList);
        com.google.android.gms.internal.ads.a.v("postal_code=", Internal.sanitize(this.postal_code), arrayList);
        com.google.android.gms.internal.ads.a.v("state=", Internal.sanitize(this.state), arrayList);
        if (!this.pre_nudge_banners.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("pre_nudge_banners=", arrayList, this.pre_nudge_banners);
        }
        DynamicSla dynamicSla = this.dynamic_sla;
        if (dynamicSla != null) {
            arrayList.add("dynamic_sla=" + dynamicSla);
        }
        com.appsflyer.internal.k.y("hide_cuisines=", arrayList, this.hide_cuisines);
        return CollectionsKt.b0(arrayList, ", ", "RestaurantInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantInfo$Accessibility;", "Lcom/squareup/wire/Message;", "", "", "alt_text", "alt_text_cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getAlt_text", "()Ljava/lang/String;", "getAlt_text_cta", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Accessibility extends Message {

        @NotNull
        public static final ProtoAdapter<Accessibility> ADAPTER = new fa(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Accessibility.class), "type.googleapis.com/swiggy.presentation.food.v2.RestaurantInfo.Accessibility", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String alt_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altTextCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String alt_text_cta;

        public /* synthetic */ Accessibility(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Accessibility a(Accessibility accessibility, ByteString byteString) {
            String str = accessibility.alt_text;
            String str2 = accessibility.alt_text_cta;
            accessibility.getClass();
            return new Accessibility(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Accessibility)) {
                return false;
            }
            Accessibility accessibility = (Accessibility) obj;
            return Intrinsics.e(unknownFields(), accessibility.unknownFields()) && Intrinsics.e(this.alt_text, accessibility.alt_text) && Intrinsics.e(this.alt_text_cta, accessibility.alt_text_cta);
        }

        @NotNull
        public final String getAlt_text() {
            return this.alt_text;
        }

        @NotNull
        public final String getAlt_text_cta() {
            return this.alt_text_cta;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.alt_text_cta.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.alt_text);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("alt_text=", Internal.sanitize(this.alt_text), arrayList);
            com.google.android.gms.internal.ads.a.v("alt_text_cta=", Internal.sanitize(this.alt_text_cta), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Accessibility{", "}", null, 56);
        }

        public Accessibility() {
            this(null, null, null, 7, null);
        }

        public Accessibility(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.alt_text = str;
            this.alt_text_cta = str2;
        }
    }

    public RestaurantInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, null, 0L, null, null, false, null, null, null, null, null, false, false, null, null, null, false, false, null, null, null, null, false, null, false, false, null, null, null, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, false, false, null, null, null, null, false, null, null, null, false, false, null, null, null, null, null, null, false, null, -1, -1, -1, -1, 511, null);
    }

    public RestaurantInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, RestaurantSlugs restaurantSlugs, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull List<String> list, float f2, boolean z, boolean z2, FeeDetails feeDetails, long j2, @NotNull String str11, @NotNull String str12, boolean z3, @NotNull String str13, RestaurantSla restaurantSla, RestaurantAvailability restaurantAvailability, AggregatedDiscountInfo aggregatedDiscountInfo, RestaurantBadges restaurantBadges, boolean z4, boolean z5, ToolTip toolTip, @NotNull List<Ribbon> list2, @NotNull String str14, boolean z6, boolean z7, @NotNull String str15, @NotNull String str16, @NotNull List<RatingDisposition> list3, UserLastRatingDetails userLastRatingDetails, boolean z8, PreOrderSlot preOrderSlot, boolean z9, boolean z10, RestaurantTakeawayInfo restaurantTakeawayInfo, @NotNull String str17, @NotNull String str18, boolean z11, @NotNull List<RestaurantLabel> list4, @NotNull String str19, int i2, AggregatedDiscountInfo aggregatedDiscountInfo2, boolean z12, @NotNull String str20, @NotNull String str21, @NotNull String str22, @NotNull String str23, @NotNull List<NudgeBanner> list5, boolean z13, HeaderBanner headerBanner, @NotNull List<GeneralPurposeInfo> list6, @NotNull List<ExpectationNotifier> list7, @NotNull List<TradeCampaignHeader> list8, @NotNull List<GeneralPurposeOuterInfo> list9, @NotNull Map<String, ItemNudge> map, BadgesEntityResponse badgesEntityResponse, @NotNull String str24, Accessibility accessibility, AggregatedDiscountInfoV3 aggregatedDiscountInfoV3, LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo, @NotNull RatingSlab ratingSlab, @NotNull String str25, @NotNull List<RestAttributes> list10, boolean z14, @NotNull RestaurantCategory restaurantCategory, @NotNull String str26, OrderabilityCommunication orderabilityCommunication, boolean z15, boolean z16, boolean z17, @NotNull String str27, BrandPages brandPages, NearestOutletNudge nearestOutletNudge, Cta cta, DisabledInfo disabledInfo, Cta cta2, AdsUI adsUI, ReviewsSummary reviewsSummary, DiscoverCartOrderabilityResponse discoverCartOrderabilityResponse, @NotNull RestaurantDisplayType restaurantDisplayType, @NotNull List<MediaDetails> list11, ShowAllOutlet showAllOutlet, boolean z18, @NotNull List<CreatorContent> list12, AggregatedDiscountInfoV4 aggregatedDiscountInfoV4, @NotNull String str28, @NotNull String str29, RxPersonalizedMarker rxPersonalizedMarker, @NotNull String str30, HelpCard helpCard, CategoryOrderValueConstraints categoryOrderValueConstraints, boolean z19, RestaurantOfferPresentationInfo restaurantOfferPresentationInfo, boolean z20, TrainOrderDetails trainOrderDetails, ExternalRatings externalRatings, @NotNull RatingsDisplayPreference ratingsDisplayPreference, BackgroundImageOverlayInfo backgroundImageOverlayInfo, PocketHeroMenuHeaderDropDown pocketHeroMenuHeaderDropDown, PocketHeroToolTip pocketHeroToolTip, @NotNull Map<String, OfferCommsStyle> map2, @NotNull MenuPageDisplayType menuPageDisplayType, PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp, @NotNull String str31, MenuHeaderLottie menuHeaderLottie, FeaturedSectionInfo featuredSectionInfo, @NotNull String str32, boolean z21, boolean z22, boolean z23, @NotNull List<String> list13, boolean z24, boolean z25, StaticRestaurantInfo staticRestaurantInfo, DishStyle dishStyle, MenuScrollConfig menuScrollConfig, RatingsPresentationConfig ratingsPresentationConfig, boolean z26, RestaurantFooterInfo restaurantFooterInfo, PriceComparisonComms priceComparisonComms, @NotNull List<PositionedWidgetBadgeList> list14, boolean z27, boolean z28, TimingsInfo timingsInfo, @NotNull String str33, @NotNull String str34, @NotNull String str35, @NotNull List<PreNudgeBanner> list15, DynamicSla dynamicSla, boolean z29, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.name = str2;
        this.city = str3;
        this.slugs = restaurantSlugs;
        this.unique_id = str4;
        this.cloudinary_image_id = str5;
        this.address = str6;
        this.locality = str7;
        this.area_name = str8;
        this.cost_for_two = str9;
        this.cost_for_two_message = str10;
        this.avg_rating = f2;
        this.veg = z;
        this.favourite = z2;
        this.fee_details = feeDetails;
        this.parent_id = j2;
        this.avg_rating_string = str11;
        this.total_ratings_string = str12;
        this.promoted = z3;
        this.ad_tracking_id = str13;
        this.sla = restaurantSla;
        this.availability = restaurantAvailability;
        this.aggregated_discount_info = aggregatedDiscountInfo;
        this.badges = restaurantBadges;
        this.select = z4;
        this.sld = z5;
        this.tool_tip = toolTip;
        this.slug_string = str14;
        this.multi_outlet = z6;
        this.third_party_address = z7;
        this.third_party_vendor = str15;
        this.new_user_default_string = str16;
        this.user_last_rating_details = userLastRatingDetails;
        this.is_preorderable = z8;
        this.pre_order_slot = preOrderSlot;
        this.is_festive_preorder = z9;
        this.is_cafe = z10;
        this.takeaway_info = restaurantTakeawayInfo;
        this.unorderable_message = str17;
        this.full_address = str18;
        this.is_open = z11;
        this.logo = str19;
        this.total_ratings = i2;
        this.aggregated_discount_info_v2 = aggregatedDiscountInfo2;
        this.has_surge = z12;
        this.type = str20;
        this.favorite = str21;
        this.similar_restaurant_available = str22;
        this.trade_campaign_headers = str23;
        this.is_slot_invalid = z13;
        this.header_banner = headerBanner;
        this.badges_v2 = badgesEntityResponse;
        this.alt_text = str24;
        this.accessibility = accessibility;
        this.aggregated_discount_info_v3 = aggregatedDiscountInfoV3;
        this.loyalty_discover_presentation_info = loyaltyDiscoverPresentationInfo;
        this.rating_slab = ratingSlab;
        this.availability_serviceability_message = str25;
        this.has_healthy_items = z14;
        this.restaurant_category = restaurantCategory;
        this.background_image = str26;
        this.orderability_communication = orderabilityCommunication;
        this.has_bestseller_items = z15;
        this.has_guiltfree_items = z16;
        this.is_guiltfree_brand = z17;
        this.brand_header_text = str27;
        this.brand_pages = brandPages;
        this.nearest_outlet_nudge = nearestOutletNudge;
        this.cta = cta;
        this.disabled_info = disabledInfo;
        this.read_reviews_cta = cta2;
        this.differentiated_ui = adsUI;
        this.reviews_summary = reviewsSummary;
        this.cart_orderability_nudge_banner = discoverCartOrderabilityResponse;
        this.display_type = restaurantDisplayType;
        this.show_all_outlet = showAllOutlet;
        this.is_newly_onboarded = z18;
        this.aggregated_discount_info_v4 = aggregatedDiscountInfoV4;
        this.area_postal_code = str28;
        this.lat_long = str29;
        this.rx_personalized_marker = rxPersonalizedMarker;
        this.restaurant_description = str30;
        this.help_card = helpCard;
        this.constraints = categoryOrderValueConstraints;
        this.enable_menuv2_bulk_edit_quantity = z19;
        this.restaurant_offer_presentation_info = restaurantOfferPresentationInfo;
        this.has_kidscategory_items = z20;
        this.train_order_details = trainOrderDetails;
        this.external_ratings = externalRatings;
        this.ratings_display_preference = ratingsDisplayPreference;
        this.background_image_overlay_info = backgroundImageOverlayInfo;
        this.pocket_hero_menu_dropdown = pocketHeroMenuHeaderDropDown;
        this.pocket_hero_tool_tip = pocketHeroToolTip;
        this.menu_page_display_type = menuPageDisplayType;
        this.pocket_hero_menu_popup = pocketHeroMenuHeaderPopUp;
        this.pocket_hero_cart_type = str31;
        this.menu_header_lottie = menuHeaderLottie;
        this.featured_section_info = featuredSectionInfo;
        this.campaign_id = str32;
        this.disable_search = z21;
        this.hide_group_order = z22;
        this.hide_additional_options = z23;
        this.has_bolt_items = z24;
        this.has_static_info = z25;
        this.static_info = staticRestaurantInfo;
        this.dish_style = dishStyle;
        this.menu_scroll_config = menuScrollConfig;
        this.ratings_presentation_config = ratingsPresentationConfig;
        this.show_eo_offer = z26;
        this.restaurant_footer_info = restaurantFooterInfo;
        this.price_comparison_comms = priceComparisonComms;
        this.enable_widget_badges = z27;
        this.hide_ratings = z28;
        this.timings_info = timingsInfo;
        this.phone = str33;
        this.postal_code = str34;
        this.state = str35;
        this.dynamic_sla = dynamicSla;
        this.hide_cuisines = z29;
        this.cuisines = Internal.immutableCopyOf("cuisines", list);
        this.ribbon = Internal.immutableCopyOf("ribbon", list2);
        this.rating_disposition_list = Internal.immutableCopyOf("rating_disposition_list", list3);
        this.labels = Internal.immutableCopyOf("labels", list4);
        this.nudge_banners = Internal.immutableCopyOf("nudge_banners", list5);
        this.general_purpose_info_list = Internal.immutableCopyOf("general_purpose_info_list", list6);
        this.expectation_notifiers = Internal.immutableCopyOf("expectation_notifiers", list7);
        this.trade_campaign_headers_v2 = Internal.immutableCopyOf("trade_campaign_headers_v2", list8);
        this.general_purpose_info_list_v2 = Internal.immutableCopyOf("general_purpose_info_list_v2", list9);
        this.item_nudges = Internal.immutableCopyOf("item_nudges", map);
        this.attributes = Internal.immutableCopyOf(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, list10);
        this.media_details = Internal.immutableCopyOf("media_details", list11);
        this.creator_contents = Internal.immutableCopyOf("creator_contents", list12);
        this.offer_comms_style = Internal.immutableCopyOf("offer_comms_style", map2);
        this.request_contexts = Internal.immutableCopyOf("request_contexts", list13);
        this.widget_badges = Internal.immutableCopyOf("widget_badges", list14);
        this.pre_nudge_banners = Internal.immutableCopyOf("pre_nudge_banners", list15);
    }
}
