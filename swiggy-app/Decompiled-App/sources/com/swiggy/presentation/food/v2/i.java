package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        AdsDifferentiatedMediaDetails.AdsMediaEnum adsMediaEnumDecode = AdsDifferentiatedMediaDetails.AdsMediaEnum.ADS_MEDIA_ENUM_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        AdsImageAnimationDetails adsImageAnimationDetailsDecode = null;
        long jLongValue = 0;
        AdsLottie adsLottieDecode = null;
        AdsVideo adsVideoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AdsDifferentiatedMediaDetails(jLongValue, adsMediaEnumDecode, adsLottieDecode, adsVideoDecode, adsImageAnimationDetailsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag == 2) {
                try {
                    adsMediaEnumDecode = AdsDifferentiatedMediaDetails.AdsMediaEnum.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 3) {
                adsLottieDecode = AdsLottie.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                adsVideoDecode = AdsVideo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                adsImageAnimationDetailsDecode = AdsImageAnimationDetails.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AdsDifferentiatedMediaDetails adsDifferentiatedMediaDetails = (AdsDifferentiatedMediaDetails) obj;
        if (adsDifferentiatedMediaDetails.getMax_duration() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(adsDifferentiatedMediaDetails.getMax_duration()));
        }
        if (!Intrinsics.e(adsDifferentiatedMediaDetails.getMedia_type(), AdsDifferentiatedMediaDetails.AdsMediaEnum.ADS_MEDIA_ENUM_INVALID.INSTANCE)) {
            AdsDifferentiatedMediaDetails.AdsMediaEnum.ADAPTER.encodeWithTag(protoWriter, 2, adsDifferentiatedMediaDetails.getMedia_type());
        }
        if (adsDifferentiatedMediaDetails.getLottie() != null) {
            AdsLottie.ADAPTER.encodeWithTag(protoWriter, 3, adsDifferentiatedMediaDetails.getLottie());
        }
        if (adsDifferentiatedMediaDetails.getVideo() != null) {
            AdsVideo.ADAPTER.encodeWithTag(protoWriter, 4, adsDifferentiatedMediaDetails.getVideo());
        }
        if (adsDifferentiatedMediaDetails.getImage_animation() != null) {
            AdsImageAnimationDetails.ADAPTER.encodeWithTag(protoWriter, 5, adsDifferentiatedMediaDetails.getImage_animation());
        }
        protoWriter.writeBytes(adsDifferentiatedMediaDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AdsDifferentiatedMediaDetails adsDifferentiatedMediaDetails = (AdsDifferentiatedMediaDetails) obj;
        int iE = adsDifferentiatedMediaDetails.unknownFields().e();
        if (adsDifferentiatedMediaDetails.getMax_duration() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(adsDifferentiatedMediaDetails.getMax_duration()));
        }
        if (!Intrinsics.e(adsDifferentiatedMediaDetails.getMedia_type(), AdsDifferentiatedMediaDetails.AdsMediaEnum.ADS_MEDIA_ENUM_INVALID.INSTANCE)) {
            iE += AdsDifferentiatedMediaDetails.AdsMediaEnum.ADAPTER.encodedSizeWithTag(2, adsDifferentiatedMediaDetails.getMedia_type());
        }
        if (adsDifferentiatedMediaDetails.getLottie() != null) {
            iE += AdsLottie.ADAPTER.encodedSizeWithTag(3, adsDifferentiatedMediaDetails.getLottie());
        }
        if (adsDifferentiatedMediaDetails.getVideo() != null) {
            iE += AdsVideo.ADAPTER.encodedSizeWithTag(4, adsDifferentiatedMediaDetails.getVideo());
        }
        return adsDifferentiatedMediaDetails.getImage_animation() != null ? AdsImageAnimationDetails.ADAPTER.encodedSizeWithTag(5, adsDifferentiatedMediaDetails.getImage_animation()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AdsDifferentiatedMediaDetails adsDifferentiatedMediaDetails = (AdsDifferentiatedMediaDetails) obj;
        AdsLottie lottie = adsDifferentiatedMediaDetails.getLottie();
        AdsLottie adsLottieRedact = lottie != null ? AdsLottie.ADAPTER.redact(lottie) : null;
        AdsVideo video = adsDifferentiatedMediaDetails.getVideo();
        AdsVideo adsVideoRedact = video != null ? AdsVideo.ADAPTER.redact(video) : null;
        AdsImageAnimationDetails image_animation = adsDifferentiatedMediaDetails.getImage_animation();
        return AdsDifferentiatedMediaDetails.a(adsDifferentiatedMediaDetails, adsLottieRedact, adsVideoRedact, image_animation != null ? AdsImageAnimationDetails.ADAPTER.redact(image_animation) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AdsDifferentiatedMediaDetails adsDifferentiatedMediaDetails = (AdsDifferentiatedMediaDetails) obj;
        reverseProtoWriter.writeBytes(adsDifferentiatedMediaDetails.unknownFields());
        if (adsDifferentiatedMediaDetails.getImage_animation() != null) {
            AdsImageAnimationDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 5, adsDifferentiatedMediaDetails.getImage_animation());
        }
        if (adsDifferentiatedMediaDetails.getVideo() != null) {
            AdsVideo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, adsDifferentiatedMediaDetails.getVideo());
        }
        if (adsDifferentiatedMediaDetails.getLottie() != null) {
            AdsLottie.ADAPTER.encodeWithTag(reverseProtoWriter, 3, adsDifferentiatedMediaDetails.getLottie());
        }
        if (!Intrinsics.e(adsDifferentiatedMediaDetails.getMedia_type(), AdsDifferentiatedMediaDetails.AdsMediaEnum.ADS_MEDIA_ENUM_INVALID.INSTANCE)) {
            AdsDifferentiatedMediaDetails.AdsMediaEnum.ADAPTER.encodeWithTag(reverseProtoWriter, 2, adsDifferentiatedMediaDetails.getMedia_type());
        }
        if (adsDifferentiatedMediaDetails.getMax_duration() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(adsDifferentiatedMediaDetails.getMax_duration()));
        }
    }
}
