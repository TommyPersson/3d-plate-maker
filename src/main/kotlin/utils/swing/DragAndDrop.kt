package utils.swing

import java.awt.datatransfer.DataFlavor
import java.awt.dnd.DnDConstants
import java.awt.dnd.DropTarget
import java.awt.dnd.DropTargetDragEvent
import java.awt.dnd.DropTargetDropEvent
import java.awt.dnd.DropTargetEvent
import java.awt.dnd.DropTargetListener
import java.io.File


fun fileDropTarget(handler: (File) -> Unit): DropTarget {
    val listener = object : DropTargetListener {
        override fun dragEnter(dtde: DropTargetDragEvent) {
        }

        override fun dragOver(dtde: DropTargetDragEvent) {
        }

        override fun dropActionChanged(dtde: DropTargetDragEvent) {
        }

        override fun dragExit(dte: DropTargetEvent) {
        }

        override fun drop(dtde: DropTargetDropEvent) {
            dtde.acceptDrop(DnDConstants.ACTION_COPY_OR_MOVE)

            val files = dtde.transferable.getTransferData(DataFlavor.javaFileListFlavor) as List<File>
            if (files.size == 1) {
                handler(files[0])
            }
        }
    }

    return DropTarget(null, DnDConstants.ACTION_COPY_OR_MOVE, listener)
}