package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        boolean zBooleanValue = false;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DidYouMean(strDecode, strDecode4, strDecode2, zBooleanValue, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DidYouMean didYouMean = (DidYouMean) obj;
        if (!Intrinsics.e(didYouMean.getSpell_correction_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, didYouMean.getSpell_correction_string());
        }
        if (!Intrinsics.e(didYouMean.getSpell_correction_highlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, didYouMean.getSpell_correction_highlight_pre_string());
        }
        if (!Intrinsics.e(didYouMean.getSpell_correction_highlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, didYouMean.getSpell_correction_highlight_post_string());
        }
        if (didYouMean.getIs_spell_corrected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(didYouMean.getIs_spell_corrected()));
        }
        if (!Intrinsics.e(didYouMean.getSpell_corrected_query(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, didYouMean.getSpell_corrected_query());
        }
        protoWriter.writeBytes(didYouMean.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DidYouMean didYouMean = (DidYouMean) obj;
        int iE = didYouMean.unknownFields().e();
        if (!Intrinsics.e(didYouMean.getSpell_correction_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, didYouMean.getSpell_correction_string());
        }
        if (!Intrinsics.e(didYouMean.getSpell_correction_highlight_pre_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, didYouMean.getSpell_correction_highlight_pre_string());
        }
        if (!Intrinsics.e(didYouMean.getSpell_correction_highlight_post_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, didYouMean.getSpell_correction_highlight_post_string());
        }
        if (didYouMean.getIs_spell_corrected()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(didYouMean.getIs_spell_corrected()));
        }
        return !Intrinsics.e(didYouMean.getSpell_corrected_query(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, didYouMean.getSpell_corrected_query()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DidYouMean.a((DidYouMean) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DidYouMean didYouMean = (DidYouMean) obj;
        reverseProtoWriter.writeBytes(didYouMean.unknownFields());
        if (!Intrinsics.e(didYouMean.getSpell_corrected_query(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, didYouMean.getSpell_corrected_query());
        }
        if (didYouMean.getIs_spell_corrected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(didYouMean.getIs_spell_corrected()));
        }
        if (!Intrinsics.e(didYouMean.getSpell_correction_highlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, didYouMean.getSpell_correction_highlight_post_string());
        }
        if (!Intrinsics.e(didYouMean.getSpell_correction_highlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, didYouMean.getSpell_correction_highlight_pre_string());
        }
        if (Intrinsics.e(didYouMean.getSpell_correction_string(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, didYouMean.getSpell_correction_string());
    }
}
