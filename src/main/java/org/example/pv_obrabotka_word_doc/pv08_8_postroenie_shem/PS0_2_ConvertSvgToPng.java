package org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem;

import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.image.PNGTranscoder;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class PS0_2_ConvertSvgToPng {

    public static byte[] convertSvgToPng(
            String svg,
            int width,
            int height,
            float scale
    ) throws IOException {

        PNGTranscoder transcoder = new PNGTranscoder();

        transcoder.addTranscodingHint(
                PNGTranscoder.KEY_WIDTH,
                width * scale
        );

        transcoder.addTranscodingHint(
                PNGTranscoder.KEY_HEIGHT,
                height * scale
        );

        try (
                ByteArrayInputStream input =
                        new ByteArrayInputStream(
                                svg.getBytes(StandardCharsets.UTF_8)
                        );

                ByteArrayOutputStream output =
                        new ByteArrayOutputStream()
        ) {

            transcoder.transcode(
                    new TranscoderInput(input),
                    new TranscoderOutput(output)
            );

            return output.toByteArray();

        } catch (Exception e) {

            throw new IOException(
                    "Failed to convert SVG to PNG",
                    e
            );
        }
    }
}
