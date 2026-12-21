package com.example.demo

import java.io.ByteArrayInputStream
import java.nio.charset.StandardCharsets
import javax.xml.parsers.DocumentBuilderFactory

final case class Order(id: String, items: Seq[String])

/** Reads the orders partners send as XML. */
object OrderParser {
  def parse(xml: String): Order = {
    val factory = DocumentBuilderFactory.newInstance()
    val builder = factory.newDocumentBuilder()
    val root = builder.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8))).getDocumentElement
    val items = root.getElementsByTagName("item")
    Order(root.getAttribute("id"), (0 until items.getLength).map(i => items.item(i).getTextContent))
  }
}
