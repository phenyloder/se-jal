import pypdf

reader = pypdf.PdfReader("UseCase For Automation Excercise.pdf")
print(f"Total pages: {len(reader.pages)}")

for i, page in enumerate(reader.pages):
    print(f"\n--- PAGE {i+1} ---")
    print(page.extract_text())
