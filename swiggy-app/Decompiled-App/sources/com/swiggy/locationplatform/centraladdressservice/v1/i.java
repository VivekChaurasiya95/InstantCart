package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        VoiceDirections voiceDirectionsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AddressMedia(arrayList, voiceDirectionsDecode, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Image.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                voiceDirectionsDecode = VoiceDirections.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList2.add(Image.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AddressMedia addressMedia = (AddressMedia) obj;
        ProtoAdapter<Image> protoAdapter = Image.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, addressMedia.getImages());
        if (addressMedia.getVoice_directions() != null) {
            VoiceDirections.ADAPTER.encodeWithTag(protoWriter, 2, addressMedia.getVoice_directions());
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, addressMedia.getExt_uploaded_images());
        protoWriter.writeBytes(addressMedia.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AddressMedia addressMedia = (AddressMedia) obj;
        int iE = addressMedia.unknownFields().e();
        ProtoAdapter<Image> protoAdapter = Image.ADAPTER;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(1, addressMedia.getImages()) + iE;
        if (addressMedia.getVoice_directions() != null) {
            iEncodedSizeWithTag += VoiceDirections.ADAPTER.encodedSizeWithTag(2, addressMedia.getVoice_directions());
        }
        return protoAdapter.asRepeated().encodedSizeWithTag(3, addressMedia.getExt_uploaded_images()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AddressMedia addressMedia = (AddressMedia) obj;
        List<Image> images = addressMedia.getImages();
        ProtoAdapter<Image> protoAdapter = Image.ADAPTER;
        List listM256redactElements = Internal.m256redactElements(images, protoAdapter);
        VoiceDirections voice_directions = addressMedia.getVoice_directions();
        return new AddressMedia(listM256redactElements, voice_directions != null ? VoiceDirections.ADAPTER.redact(voice_directions) : null, Internal.m256redactElements(addressMedia.getExt_uploaded_images(), protoAdapter), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AddressMedia addressMedia = (AddressMedia) obj;
        reverseProtoWriter.writeBytes(addressMedia.unknownFields());
        ProtoAdapter<Image> protoAdapter = Image.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 3, addressMedia.getExt_uploaded_images());
        if (addressMedia.getVoice_directions() != null) {
            VoiceDirections.ADAPTER.encodeWithTag(reverseProtoWriter, 2, addressMedia.getVoice_directions());
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 1, addressMedia.getImages());
    }
}
